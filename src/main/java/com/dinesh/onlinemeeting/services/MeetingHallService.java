package com.dinesh.onlinemeeting.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dinesh.onlinemeeting.repository.MeetingHallRepository;
import com.dinesh.onlinemeeting.entity.MeetingsHalls;

@Service
public class MeetingHallService {
    
    private final MeetingHallRepository meetingHallRepository; // Fixed spelling

    public MeetingHallService(MeetingHallRepository meetingHallRepository) {
        this.meetingHallRepository = meetingHallRepository; // Fixed spelling
    }
    
    public List<MeetingsHalls> getAllHalls() {
        return meetingHallRepository.findAll();
    }
    
    public MeetingsHalls addHall(MeetingsHalls meetingHall) {
        meetingHall.setAvailable(true);
        return meetingHallRepository.save(meetingHall);
    }
    
    public void deleteHall(int id) {
        if (!meetingHallRepository.existsById(id)) {
            throw new RuntimeException("Hall with ID " + id + " does not exist.");
        }
        meetingHallRepository.deleteById(id);
    }
}
