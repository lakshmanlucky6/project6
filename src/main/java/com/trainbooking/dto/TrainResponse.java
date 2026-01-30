package com.trainbooking.dto;

import java.time.LocalTime;
import java.util.List;

public class TrainResponse {
    private Long trainId;
    private String trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private LocalTime arrivalTime;
    private LocalTime destinationTime;
    private String runningDays;
    private List<CategoryDTO> categories;
    private List<ScheduleResponse> schedules;
    
    // Constructors
    public TrainResponse() {
    }
    
    public TrainResponse(Long trainId, String trainNumber, String trainName, String source, 
                        String destination, LocalTime arrivalTime, LocalTime destinationTime,
                        String runningDays, List<CategoryDTO> categories, List<ScheduleResponse> schedules) {
        this.trainId = trainId;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.arrivalTime = arrivalTime;
        this.destinationTime = destinationTime;
        this.runningDays = runningDays;
        this.categories = categories;
        this.schedules = schedules;
    }
    
    // Getters and Setters
    public Long getTrainId() {
        return trainId;
    }
    
    public void setTrainId(Long trainId) {
        this.trainId = trainId;
    }
    
    public String getTrainNumber() {
        return trainNumber;
    }
    
    public void setTrainNumber(String trainNumber) {
        this.trainNumber = trainNumber;
    }
    
    public String getTrainName() {
        return trainName;
    }
    
    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }
    
    public String getSource() {
        return source;
    }
    
    public void setSource(String source) {
        this.source = source;
    }
    
    public String getDestination() {
        return destination;
    }
    
    public void setDestination(String destination) {
        this.destination = destination;
    }
    
    public LocalTime getArrivalTime() {
        return arrivalTime;
    }
    
    public void setArrivalTime(LocalTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    
    public LocalTime getDestinationTime() {
        return destinationTime;
    }
    
    public void setDestinationTime(LocalTime destinationTime) {
        this.destinationTime = destinationTime;
    }
    
    public String getRunningDays() {
        return runningDays;
    }
    
    public void setRunningDays(String runningDays) {
        this.runningDays = runningDays;
    }
    
    public List<CategoryDTO> getCategories() {
        return categories;
    }
    
    public void setCategories(List<CategoryDTO> categories) {
        this.categories = categories;
    }
    
    public List<ScheduleResponse> getSchedules() {
        return schedules;
    }
    
    public void setSchedules(List<ScheduleResponse> schedules) {
        this.schedules = schedules;
    }
}
