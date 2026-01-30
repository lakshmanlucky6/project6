package com.trainbooking.dto;

public class CategoryDTO {
    private String type;
    private Integer capacity;
    private Integer fare;
    
    // Constructors
    public CategoryDTO() {
    }
    
    public CategoryDTO(String type, Integer capacity, Integer fare) {
        this.type = type;
        this.capacity = capacity;
        this.fare = fare;
    }
    
    // Getters and Setters
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public Integer getCapacity() {
        return capacity;
    }
    
    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }
    
    public Integer getFare() {
        return fare;
    }
    
    public void setFare(Integer fare) {
        this.fare = fare;
    }
}
