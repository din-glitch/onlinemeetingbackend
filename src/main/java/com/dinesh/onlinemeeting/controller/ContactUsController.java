package com.dinesh.onlinemeeting.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dinesh.onlinemeeting.entity.ContactUs;
import com.dinesh.onlinemeeting.repository.ContactUsRepository;

@RestController
@RequestMapping("/api")  // base path for all endpoints
@CrossOrigin(origins = "*")
public class ContactUsController {

    private final ContactUsRepository contactUsRepository;

    
    public ContactUsController(ContactUsRepository contactUsRepository) {
        this.contactUsRepository = contactUsRepository;
    }

    @PostMapping("/contact-us")
    public ResponseEntity<String> addContactDetails(@RequestBody ContactUs contactUs) {
        try {
            if (contactUs.getName() == null || contactUs.getEmail() == null || contactUs.getMessage() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Name, email, and message are required.");
            }

            contactUsRepository.save(contactUs);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Message submitted successfully.");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred while saving contact details.");
        }
    }
}
