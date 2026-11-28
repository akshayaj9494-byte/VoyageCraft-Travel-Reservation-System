package com.voyagecraft.bookingservice.service;

import com.voyagecraft.bookingservice.dto.PackageResponse;
import com.voyagecraft.bookingservice.dto.PaymentRequest;
import com.voyagecraft.bookingservice.entity.Booking;
import com.voyagecraft.bookingservice.repository.BookingRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RestClient restClient;

    public BookingService(
            BookingRepository bookingRepository,
            RestClient.Builder restClientBuilder) {

        this.bookingRepository = bookingRepository;
        this.restClient = restClientBuilder.build();
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    public Booking createBooking(Booking booking) {

        // ==========================================
        // STEP 1: GET PACKAGE
        // ==========================================

        PackageResponse travelPackage = restClient.get()
                .uri(
                        "http://PACKAGE-SERVICE/packages/{id}",
                        booking.getPackageId()
                )
                .retrieve()
                .body(PackageResponse.class);

        if (travelPackage == null) {
            throw new RuntimeException("Package not found");
        }

        if (travelPackage.getAvailability() == null ||
                travelPackage.getAvailability() <= 0) {

            throw new RuntimeException("Package is not available");
        }

        // ==========================================
        // STEP 2: CREATE PENDING BOOKING
        // ==========================================

        booking.setStatus("PENDING");

        Booking savedBooking = bookingRepository.save(booking);

        try {

            // ==========================================
            // STEP 3: PAYMENT
            // ==========================================

            PaymentRequest paymentRequest =
                    new PaymentRequest(
                            savedBooking.getBookingId(),
                            travelPackage.getPrice(),
                            "SUCCESS"
                    );

            PaymentRequest paymentResponse = restClient.post()
                    .uri("http://PAYMENT-SERVICE/payments")
                    .body(paymentRequest)
                    .retrieve()
                    .body(PaymentRequest.class);

            // ==========================================
            // STEP 4: CHECK PAYMENT
            // ==========================================

            if (paymentResponse == null ||
                    !"SUCCESS".equalsIgnoreCase(
                            paymentResponse.getStatus())) {

                savedBooking.setStatus("PAYMENT_FAILED");

                return bookingRepository.save(savedBooking);
            }

            // ==========================================
            // STEP 5: REDUCE PACKAGE AVAILABILITY
            // ==========================================

            PackageResponse updatedPackage = restClient.put()
                    .uri(
                            "http://PACKAGE-SERVICE/packages/{id}/reduce-availability",
                            booking.getPackageId()
                    )
                    .retrieve()
                    .body(PackageResponse.class);

            if (updatedPackage == null) {
                throw new RuntimeException(
                        "Package availability update failed"
                );
            }

            // ==========================================
            // STEP 6: CONFIRM BOOKING
            // ==========================================

            savedBooking.setStatus("CONFIRMED");

            return bookingRepository.save(savedBooking);

        } catch (Exception e) {

            savedBooking.setStatus("FAILED");

            bookingRepository.save(savedBooking);

            throw new RuntimeException(
                    "Booking process failed: " + e.getMessage()
            );
        }
    }

    public Booking updateBooking(
            Long id,
            Booking updatedBooking) {

        Booking existingBooking =
                bookingRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Booking not found"
                                )
                        );

        existingBooking.setUserId(
                updatedBooking.getUserId()
        );

        existingBooking.setPackageId(
                updatedBooking.getPackageId()
        );

        existingBooking.setStatus(
                updatedBooking.getStatus()
        );

        return bookingRepository.save(existingBooking);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}