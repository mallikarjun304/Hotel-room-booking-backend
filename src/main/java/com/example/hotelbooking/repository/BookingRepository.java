package com.example.hotelbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotelbooking.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
