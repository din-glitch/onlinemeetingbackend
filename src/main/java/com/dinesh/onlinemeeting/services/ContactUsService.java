package com.dinesh.onlinemeeting.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dinesh.onlinemeeting.entity.ContactUs;
import com.dinesh.onlinemeeting.repository.ContactUsRepository;

@Service
public class ContactUsService {

    @Autowired
    private ContactUsRepository contactUsRepository;

    // Save a new contact-us message
    public ContactUs saveMessage(ContactUs message) {
        return contactUsRepository.save(message);
    }

    // Get all messages
    public List<ContactUs> getAllMessages() {
        return contactUsRepository.findAll();
    }

    // Get a single message by ID
    public Optional<ContactUs> getMessageById(Integer id) {
        return contactUsRepository.findById(id);
    }

    // Delete a message by ID
    public void deleteMessage(Integer id) {
        contactUsRepository.deleteById(id);
    }
}
