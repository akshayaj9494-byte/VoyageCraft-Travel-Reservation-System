package com.voyagecraft.paymentservice.service;

import com.voyagecraft.paymentservice.entity.Payment;
import com.voyagecraft.paymentservice.repository.PaymentRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    public Payment createPayment(Payment payment) {

        if (payment.getStatus() == null ||
                payment.getStatus().isBlank()) {

            payment.setStatus("SUCCESS");
        }

        return paymentRepository.save(payment);
    }

    public Payment updatePayment(Long id, Payment updatedPayment) {

        Payment existingPayment =
                paymentRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Payment not found"));

        existingPayment.setBookingId(
                updatedPayment.getBookingId());

        existingPayment.setAmount(
                updatedPayment.getAmount());

        existingPayment.setStatus(
                updatedPayment.getStatus());

        return paymentRepository.save(existingPayment);
    }

    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
}