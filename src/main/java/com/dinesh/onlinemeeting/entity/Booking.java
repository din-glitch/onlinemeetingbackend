package com.dinesh.onlinemeeting.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookingId;

    @Column(nullable = false)
    private String bookingDate;   // Consider changing to LocalDate

    @Column(nullable = false)
    private String startTime;     // Consider changing to LocalTime

    @Column(nullable = false)
    private String endTime;       // Consider changing to LocalTime

    @Column(nullable = false)
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore  // to prevent recursion in JSON
    private User user;

    @ManyToOne
    @JoinColumn(name = "meeting_hall_id", nullable = false)
    @JsonIgnore  // to prevent recursion in JSON
    private MeetingsHalls meetingHalls;

    public Booking() {
        super();
    }

    public Booking(Integer bookingId, String bookingDate, String startTime, String endTime, String status, User user,
                   MeetingsHalls meetingHalls) {
        super();
        this.bookingId = bookingId;
        this.bookingDate = bookingDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.user = user;
        this.meetingHalls = meetingHalls;
    }

    // Getters and Setters
    public Integer getBookingId() {
        return bookingId;
    }
    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }
    public String getBookingDate() {
        return bookingDate;
    }
    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }
    public String getStartTime() {
        return startTime;
    }
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }
    public String getEndTime() {
        return endTime;
    }
    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public MeetingsHalls getMeetingHalls() {
        return meetingHalls;
    }
    public void setMeetingHalls(MeetingsHalls meetingHalls) {
        this.meetingHalls = meetingHalls;
    }

    @Override
    public String toString() {
        return "Booking [bookingId=" + bookingId + ", bookingDate=" + bookingDate +
               ", startTime=" + startTime + ", endTime=" + endTime + ", status=" + status + "]";
    }
}
