package com.example.hotelbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.hotelbooking.model.Booking;
import com.example.hotelbooking.service.BookingService;

@RestController
@RequestMapping("/bookings")
//@CrossOrigin(origins = "http://localhost:5173")
@CrossOrigin(origins = "https://hotel-room-booking-three.vercel.app/")
public class BookingController {

    @Autowired
    private BookingService service;

    // Add booking
    @PostMapping
    public Booking addBooking(@RequestBody Booking booking) {
        return service.addBooking(booking);
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public Booking getBooking(@PathVariable Long id) {
        return service.getBookingById(id);
    }

    // Get all bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return service.getAllBookings();
    }

    // Update booking
    @PutMapping("/{id}")
    public Booking updateBooking(@PathVariable Long id, @RequestBody Booking booking) {
        return service.updateBooking(id, booking);
    }

    // Delete booking
    @DeleteMapping("/{id}")
    public void deleteBooking(@PathVariable Long id) {
        service.deleteBooking(id);
    }
}
