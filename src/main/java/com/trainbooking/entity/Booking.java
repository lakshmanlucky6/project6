package com.trainbooking.entity;

import com.trainbooking.enums.BookingStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "bookings")
public class Booking {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Long bookingId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "schedule_id", nullable = false)
    private TrainSchedule schedule;
    
    @Column(name = "booked_seats", columnDefinition = "TEXT", nullable = false)
    private String bookedSeats; // JSON String of indices: [2, 5, 6]
    
    @Column(name = "total_fare", nullable = false)
    private BigDecimal totalFare;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "booking_status", nullable = false)
    private BookingStatus bookingStatus;
    
    // Constructors
    public Booking() {
    }
    
    public Booking(Long bookingId, User user, TrainSchedule schedule, String bookedSeats, 
                   BigDecimal totalFare, BookingStatus bookingStatus) {
        this.bookingId = bookingId;
        this.user = user;
        this.schedule = schedule;
        this.bookedSeats = bookedSeats;
        this.totalFare = totalFare;
        this.bookingStatus = bookingStatus;
    }
    
    // Getters and Setters
    public Long getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public TrainSchedule getSchedule() {
        return schedule;
    }
    
    public void setSchedule(TrainSchedule schedule) {
        this.schedule = schedule;
    }
    
    public String getBookedSeats() {
        return bookedSeats;
    }
    
    public void setBookedSeats(String bookedSeats) {
        this.bookedSeats = bookedSeats;
    }
    
    public BigDecimal getTotalFare() {
        return totalFare;
    }
    
    public void setTotalFare(BigDecimal totalFare) {
        this.totalFare = totalFare;
    }
    
    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }
    
    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
