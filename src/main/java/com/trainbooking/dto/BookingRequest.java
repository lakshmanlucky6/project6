package com.trainbooking.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class BookingRequest {
    
    @NotNull(message = "Schedule ID is required")
    private Long scheduleId;
    
    @NotNull(message = "Coach type is required")
    private String coachType;
    
    @Valid
    @Size(min = 1, message = "At least one passenger is required")
    private List<PassengerRequest> passengers;
    
    // Constructors
    public BookingRequest() {
    }
    
    public BookingRequest(Long scheduleId, String coachType, List<PassengerRequest> passengers) {
        this.scheduleId = scheduleId;
        this.coachType = coachType;
        this.passengers = passengers;
    }
    
    // Getters and Setters
    public Long getScheduleId() {
        return scheduleId;
    }
    
    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }
    
    public String getCoachType() {
        return coachType;
    }
    
    public void setCoachType(String coachType) {
        this.coachType = coachType;
    }
    
    public List<PassengerRequest> getPassengers() {
        return passengers;
    }
    
    public void setPassengers(List<PassengerRequest> passengers) {
        this.passengers = passengers;
    }
}
