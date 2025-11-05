package com.dinesh.onlinemeeting.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String mobile;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;

    private String profileUrl;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Booking> bookings;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Notification> notifications;

    public User() {
        this.role = "USER"; // default role
    }

    public User(Integer id, String name, String email, String mobile, String password, String role, String profileUrl,
                List<Booking> bookings, List<Notification> notifications) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.password = password;
        this.role = role;
        this.profileUrl = profileUrl;
        this.bookings = bookings;
        this.notifications = notifications;
    }

    // Getters and setters ...

    @Override
    public String toString() {
        return "User [id=" + id + ", name=" + name + ", email=" + email +
               ", mobile=" + mobile + ", role=" + role + ", profileUrl=" + profileUrl + "]";
        // Password, bookings, and notifications intentionally excluded
    }
}
