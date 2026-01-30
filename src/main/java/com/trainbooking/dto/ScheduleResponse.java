package com.trainbooking.dto;

import java.time.LocalDate;

public class ScheduleResponse {
    private Long scheduleId;
    private Long trainId;
    private LocalDate date;
    private String coachType;
    private Integer availableSeats;
    private Integer totalSeats;
    private Integer fare;
    
    // Constructors
    public ScheduleResponse() {
    }
    
    public ScheduleResponse(Long scheduleId, Long trainId, LocalDate date, String coachType,
                           Integer availableSeats, Integer totalSeats, Integer fare) {
        this.scheduleId = scheduleId;
        this.trainId = trainId;
        this.date = date;
        this.coachType = coachType;
        this.availableSeats = availableSeats;
        this.totalSeats = totalSeats;
        this.fare = fare;
    }
    
    // Getters and Setters
    public Long getScheduleId() {
        return scheduleId;
    }
    
    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }
    
    public Long getTrainId() {
        return trainId;
    }
    
    public void setTrainId(Long trainId) {
        this.trainId = trainId;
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
    
    public Integer getAvailableSeats() {
        return availableSeats;
    }
    
    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }
    
    public Integer getTotalSeats() {
        return totalSeats;
    }
    
    public void setTotalSeats(Integer totalSeats) {
        this.totalSeats = totalSeats;
    }
    
    public Integer getFare() {
        return fare;
    }
    
    public void setFare(Integer fare) {
        this.fare = fare;
    }
}
