package com.trainbooking.entity;

import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(name = "trains")
public class Train {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "train_id")
    private Long trainId;
    
    @Column(name = "train_number", unique = true, nullable = false)
    private String trainNumber;
    
    @Column(name = "train_name", nullable = false)
    private String trainName;
    
    @Column(nullable = false)
    private String source;
    
    @Column(nullable = false)
    private String destination;
    
    @Column(name = "arrival_time", nullable = false)
    private LocalTime arrivalTime;
    
    @Column(name = "destination_time", nullable = false)
    private LocalTime destinationTime;
    
    @Column(name = "running_days", nullable = false)
    private String runningDays; // e.g., "Monday,Wednesday,Friday"
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String categories; // JSON String: [{"type": "AC", "capacity": 50, "fare": 1200}, ...]
    
    // Constructors
    public Train() {
    }
    
    public Train(Long trainId, String trainNumber, String trainName, String source, String destination,
                 LocalTime arrivalTime, LocalTime destinationTime, String runningDays, String categories) {
        this.trainId = trainId;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.arrivalTime = arrivalTime;
        this.destinationTime = destinationTime;
        this.runningDays = runningDays;
        this.categories = categories;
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
    
    public String getCategories() {
        return categories;
    }
    
    public void setCategories(String categories) {
        this.categories = categories;
    }
}
