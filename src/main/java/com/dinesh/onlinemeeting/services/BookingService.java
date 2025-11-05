package com.dinesh.onlinemeeting.services;

import java.util.List;
import java.util.Optional;


import org.springframework.stereotype.Service;

import com.dinesh.onlinemeeting.repository.BookingRepository;
import com.dinesh.onlinemeeting.entity.Booking;

@Service
public class BookingService {
    
    private final BookingRepository bookingRepository;
    
   
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
    
    public List<Booking> isHallAvailable(Booking booking) {
        return bookingRepository.checkHallAvailability(
            booking.getMeetingHalls().getId(),
            booking.getBookingDate(),
            booking.getStartTime(),
            booking.getEndTime()
        );
    }
    
    public Booking addBooking(Booking booking) {
        List<Booking> existingBookings = isHallAvailable(booking);
        if (existingBookings.isEmpty()) {
            booking.setStatus("BOOKED");
            return bookingRepository.save(booking);
        }
        return null; // or throw new IllegalStateException("Hall not available for booking");
    }
    
    public List<Booking> allBookings() {
        return bookingRepository.findAll();
    }
    
    public List<Booking> getBookingDetails(int userId) {
        return bookingRepository.findByUserIdOrderByBookingIdDesc(userId);
    }
    
    public int cancelBooking(Booking booking) {
        booking.setStatus("CANCELLED");
        return bookingRepository.updateBookingStatus(booking.getBookingId(), booking.getStatus());
    }
    
    public Booking updateBooking(int id, Booking updatedBooking) {
        Optional<Booking> optionalBooking = bookingRepository.findById(id);
        if (optionalBooking.isPresent()) {
            Booking existingBooking = optionalBooking.get();
            existingBooking.setBookingDate(updatedBooking.getBookingDate());
            existingBooking.setStartTime(updatedBooking.getStartTime());
            existingBooking.setEndTime(updatedBooking.getEndTime());
            return bookingRepository.save(existingBooking);
        } else {
            throw new RuntimeException("Booking not found");
        }
    }
}
