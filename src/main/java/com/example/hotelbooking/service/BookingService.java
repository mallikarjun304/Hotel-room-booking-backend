package com.example.hotelbooking.service;

import java.util.List;
import com.example.hotelbooking.model.Booking;

public interface BookingService {

    Booking addBooking(Booking booking);

    Booking getBookingById(Long id);

    List<Booking> getAllBookings();

    Booking updateBooking(Long id, Booking booking);

    void deleteBooking(Long id);
}
