package com.trainbooking.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "train_schedules", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"train_id", "date", "coach_type"}))
public class TrainSchedule {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long scheduleId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "train_id", nullable = false)
    private Train train;
    
    @Column(nullable = false)
    private LocalDate date;
    
    @Column(name = "coach_type", nullable = false)
    private String coachType; // e.g., "AC", "Sleeper"
    
    @Column(name = "seat_array", columnDefinition = "TEXT", nullable = false)
    private String seatArray; // JSON String: [1, 1, 0, 1, ...] where 1=Empty, 0=Booked
    
    // Constructors
    public TrainSchedule() {
    }
    
    public TrainSchedule(Long scheduleId, Train train, LocalDate date, String coachType, String seatArray) {
        this.scheduleId = scheduleId;
        this.train = train;
        this.date = date;
        this.coachType = coachType;
        this.seatArray = seatArray;
    }
    
    // Getters and Setters
    public Long getScheduleId() {
        return scheduleId;
    }
    
    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }
    
    public Train getTrain() {
        return train;
    }
    
    public void setTrain(Train train) {
        this.train = train;
    }
    
    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public String getCoachType() {
        return coachType;
    }
    
    public void setCoachType(String coachType) {
        this.coachType = coachType;
    }
    
    public String getSeatArray() {
        return seatArray;
    }
    
    public void setSeatArray(String seatArray) {
        this.seatArray = seatArray;
    }
}
