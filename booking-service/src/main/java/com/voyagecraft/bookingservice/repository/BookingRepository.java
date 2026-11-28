package com.voyagecraft.bookingservice.repository;

import com.voyagecraft.bookingservice.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}