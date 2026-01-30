package com.trainbooking.dto;

public class PassengerResponse {
    private Long passengerId;
    private String name;
    private Integer age;
    private String gender;
    
    // Constructors
    public PassengerResponse() {
    }
    
    public PassengerResponse(Long passengerId, String name, Integer age, String gender) {
        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    
    // Getters and Setters
    public Long getPassengerId() {
        return passengerId;
    }
    
    public void setPassengerId(Long passengerId) {
        this.passengerId = passengerId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Integer getAge() {
        return age;
    }
    
    public void setAge(Integer age) {
        this.age = age;
    }
    
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
}
