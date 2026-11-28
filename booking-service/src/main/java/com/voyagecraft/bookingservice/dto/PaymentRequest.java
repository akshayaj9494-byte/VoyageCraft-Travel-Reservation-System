package com.voyagecraft.bookingservice.dto;

public class PaymentRequest {

    private Long bookingId;
    private Double amount;
    private String status;

    public PaymentRequest() {
    }

    public PaymentRequest(Long bookingId, Double amount, String status) {
        this.bookingId = bookingId;
        this.amount = amount;
        this.status = status;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}