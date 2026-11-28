package com.voyagecraft.bookingservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClient;

import com.voyagecraft.bookingservice.dto.PackageResponse;
import com.voyagecraft.bookingservice.entity.Booking;
import com.voyagecraft.bookingservice.repository.BookingRepository;
import com.voyagecraft.bookingservice.service.BookingService;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private RestClient.Builder restClientBuilder;

    @InjectMocks
    private BookingService bookingService;

    private Booking booking;

    @BeforeEach
    void setUp() {
        booking = new Booking(1L, 1L, "PENDING");
    }

    @Test
    void shouldFindBookingById() {

        booking.setStatus("CONFIRMED");

        when(bookingRepository.findById(10L))
                .thenReturn(Optional.of(booking));

        Optional<Booking> result =
                bookingService.getBookingById(10L);

        assertNotNull(result);
        assertEquals(true, result.isPresent());
        assertEquals("CONFIRMED", result.get().getStatus());
        assertEquals(1L, result.get().getUserId());
        assertEquals(1L, result.get().getPackageId());
    }

    @Test
    void shouldReturnBookingWhenSaved() {

        Booking savedBooking =
                new Booking(1L, 1L, "CONFIRMED");

        when(bookingRepository.save(any(Booking.class)))
                .thenReturn(savedBooking);

        Booking result =
                bookingRepository.save(booking);

        assertNotNull(result);
        assertEquals("CONFIRMED", result.getStatus());
        assertEquals(1L, result.getUserId());
        assertEquals(1L, result.getPackageId());
    }
}