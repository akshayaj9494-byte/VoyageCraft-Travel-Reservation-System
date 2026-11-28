package com.voyagecraft.paymentservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.voyagecraft.paymentservice.entity.Payment;
import com.voyagecraft.paymentservice.repository.PaymentRepository;
import com.voyagecraft.paymentservice.service.PaymentService;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void shouldFindPaymentById() {

        Payment payment =
                new Payment(10L, 15000.0, "SUCCESS");

        when(paymentRepository.findById(10L))
                .thenReturn(Optional.of(payment));

        Optional<Payment> result =
                paymentService.getPaymentById(10L);

        assertNotNull(result);
        assertEquals(true, result.isPresent());
        assertEquals(10L, result.get().getBookingId());
        assertEquals(15000.0, result.get().getAmount());
        assertEquals("SUCCESS", result.get().getStatus());
    }

    @Test
    void shouldCreatePayment() {

        Payment payment =
                new Payment(10L, 15000.0, "SUCCESS");

        when(paymentRepository.save(any(Payment.class)))
                .thenReturn(payment);

        Payment result =
                paymentService.createPayment(payment);

        assertNotNull(result);
        assertEquals(10L, result.getBookingId());
        assertEquals(15000.0, result.getAmount());
        assertEquals("SUCCESS", result.getStatus());
    }
}