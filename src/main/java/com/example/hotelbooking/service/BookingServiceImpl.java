package com.example.hotelbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotelbooking.model.Booking;
import com.example.hotelbooking.repository.BookingRepository;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository repository;

    @Override
    public Booking addBooking(Booking booking) {
        return repository.save(booking);
    }

    @Override
    public Booking getBookingById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    @Override
    public List<Booking> getAllBookings() {
        return repository.findAll();
    }

    @Override
    public Booking updateBooking(Long id, Booking booking) {
        Booking existing = getBookingById(id);
        existing.setGuestName(booking.getGuestName());
        existing.setRoomType(booking.getRoomType());
        existing.setCheckInDate(booking.getCheckInDate());
        existing.setCheckOutDate(booking.getCheckOutDate());
        return repository.save(existing);
    }

    @Override
    public void deleteBooking(Long id) {
        repository.deleteById(id);
    }
}
