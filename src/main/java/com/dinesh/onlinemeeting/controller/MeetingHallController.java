package com.dinesh.onlinemeeting.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dinesh.onlinemeeting.entity.MeetingsHalls;
import com.dinesh.onlinemeeting.security.JwtUtil;
import com.dinesh.onlinemeeting.services.MeetingHallService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/meeting-hall")
@CrossOrigin(origins = "*")
public class MeetingHallController {

    private static final Logger logger = LoggerFactory.getLogger(MeetingHallController.class);

    private final MeetingHallService meetingHallService;

    private final JwtUtil jwtUtil;
    public MeetingHallController(MeetingHallService meetingHallService, JwtUtil jwtUtil) {
        this.meetingHallService = meetingHallService;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/all-halls")
    public ResponseEntity<?> getAllHalls() {
        logger.info("Fetching all meeting halls");
        return ResponseEntity.ok(meetingHallService.getAllHalls());
    }

    @PostMapping("/add-hall")
    public ResponseEntity<?> addHall(@RequestBody MeetingsHalls meetingHalls) {
        logger.info("Add hall request received: {}", meetingHalls);
        MeetingsHalls addedHall = meetingHallService.addHall(meetingHalls);

        if (addedHall != null) {
            return ResponseEntity.ok("Hall added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Hall could not be added");
        }
    }

    @DeleteMapping("/delete-hall/{id}")
    public ResponseEntity<?> deleteHall(@PathVariable int id) {
        logger.info("Delete hall request received for ID: {}", id);
        try {
            meetingHallService.deleteHall(id);
            return ResponseEntity.ok("Hall deleted successfully");
        } catch (RuntimeException e) {
            logger.error("Error deleting hall with ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("Hall not found or could not be deleted");
        }
    }
}
