package com.dinesh.onlinemeeting.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dinesh.onlinemeeting.entity.Booking;
import com.dinesh.onlinemeeting.entity.User;
import com.dinesh.onlinemeeting.repository.UserRepository;
import com.dinesh.onlinemeeting.services.BookingService;

@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingService bookingService;
    private final UserRepository userRepository;

    public BookingController(BookingService bookingService, UserRepository userRepository) {
        this.bookingService = bookingService;
        this.userRepository = userRepository;
    }

    // Book a hall
    @PostMapping
    public ResponseEntity<?> bookHall(@RequestBody Booking booking) {
        Booking createdBooking = bookingService.addBooking(booking);

        if (createdBooking != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Hall booked successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Hall is already booked at this time. Please select another slot.");
        }
    }

    // Get all bookings (admin use case)
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> bookings = bookingService.allBookings();
        return ResponseEntity.ok(bookings);
    }

    // Get bookings for current logged-in user
    @GetMapping("/my")
    public ResponseEntity<?> userBookings(Principal principal) {
        String username = principal.getName();
        User user = userRepository.findByEmail(username);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        return ResponseEntity.ok(bookingService.getBookingDetails(user.getId()));
    }

    // Cancel a booking
    @PutMapping("/cancel")
    public ResponseEntity<?> cancelBooking(@RequestBody Booking booking) {
        int result = bookingService.cancelBooking(booking);
        if (result != 0) {
            return ResponseEntity.ok("Booking canceled successfully");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Unable to cancel. Please try again later.");
    }

    // Update an existing booking
    @PutMapping("/{id}")
    public ResponseEntity<?> editBooking(@PathVariable int id, @RequestBody Booking booking) {
        try {
            Booking updatedBooking = bookingService.updateBooking(id, booking);
            return ResponseEntity.ok(updatedBooking);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Booking not found");
        }
    }
}
