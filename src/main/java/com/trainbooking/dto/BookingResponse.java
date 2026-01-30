package com.trainbooking.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class BookingResponse {
    private Long bookingId;
    private Long userId;
    private Long trainId;
    private String trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private LocalDate travelDate;
    private String coachType;
    private List<Integer> bookedSeats;
    private BigDecimal totalFare;
    private String bookingStatus;
    private List<PassengerResponse> passengers;
    
    // Constructors
    public BookingResponse() {
    }
    
    public BookingResponse(Long bookingId, Long userId, Long trainId, String trainNumber,
                          String trainName, String source, String destination, LocalDate travelDate,
                          String coachType, List<Integer> bookedSeats, BigDecimal totalFare,
                          String bookingStatus, List<PassengerResponse> passengers) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.trainId = trainId;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.travelDate = travelDate;
        this.coachType = coachType;
        this.bookedSeats = bookedSeats;
        this.totalFare = totalFare;
        this.bookingStatus = bookingStatus;
        this.passengers = passengers;
    }
    
    // Getters and Setters
    public Long getBookingId() {
        return bookingId;
    }
    
    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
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
    
    public LocalDate getTravelDate() {
        return travelDate;
    }
    
    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }
    
    public String getCoachType() {
        return coachType;
    }
    
    public void setCoachType(String coachType) {
        this.coachType = coachType;
    }
    
    public List<Integer> getBookedSeats() {
        return bookedSeats;
    }
    
    public void setBookedSeats(List<Integer> bookedSeats) {
        this.bookedSeats = bookedSeats;
    }
    
    public BigDecimal getTotalFare() {
        return totalFare;
    }
    
    public void setTotalFare(BigDecimal totalFare) {
        this.totalFare = totalFare;
    }
    
    public String getBookingStatus() {
        return bookingStatus;
    }
    
    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
    
    public List<PassengerResponse> getPassengers() {
        return passengers;
    }
    
    public void setPassengers(List<PassengerResponse> passengers) {
        this.passengers = passengers;
    }
}
