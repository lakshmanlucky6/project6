package com.trainbooking.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trainbooking.dto.CategoryDTO;
import com.trainbooking.entity.Train;
import com.trainbooking.entity.TrainSchedule;
import com.trainbooking.repository.TrainRepository;
import com.trainbooking.repository.TrainScheduleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class TrainScheduleService {
    
    private static final Logger log = LoggerFactory.getLogger(TrainScheduleService.class);
    
    private final TrainScheduleRepository trainScheduleRepository;
    private final TrainRepository trainRepository;
    private final ObjectMapper objectMapper;
    
    public TrainScheduleService(TrainScheduleRepository trainScheduleRepository, 
                               TrainRepository trainRepository, ObjectMapper objectMapper) {
        this.trainScheduleRepository = trainScheduleRepository;
        this.trainRepository = trainRepository;
        this.objectMapper = objectMapper;
    }
    
    /**
     * Dynamic Train Initiation Logic
     * Creates TrainSchedule entries for a train on a specific date if they don't exist
     */
    @Transactional
    public void initializeTrainScheduleIfNotExists(Train train, LocalDate date) {
        try {
            // Parse categories JSON
            List<CategoryDTO> categories = objectMapper.readValue(
                    train.getCategories(),
                    new TypeReference<List<CategoryDTO>>() {}
            );
            
            // For each category, create a TrainSchedule entry if it doesn't exist
            for (CategoryDTO category : categories) {
                boolean exists = trainScheduleRepository.existsByTrainAndDateAndCoachType(
                        train, date, category.getType()
                );
                
                if (!exists) {
                    // Initialize seatArray with 1s (empty seats) based on capacity
                    List<Integer> seatArray = new ArrayList<>();
                    for (int i = 0; i < category.getCapacity(); i++) {
                        seatArray.add(1); // 1 = Empty
                    }
                    
                    String seatArrayJson = objectMapper.writeValueAsString(seatArray);
                    
                    TrainSchedule schedule = new TrainSchedule();
                    schedule.setTrain(train);
                    schedule.setDate(date);
                    schedule.setCoachType(category.getType());
                    schedule.setSeatArray(seatArrayJson);
                    
                    trainScheduleRepository.save(schedule);
                    log.info("Created TrainSchedule for Train ID: {}, Date: {}, CoachType: {}", 
                            train.getTrainId(), date, category.getType());
                }
            }
        } catch (Exception e) {
            log.error("Error initializing train schedule for Train ID: {}, Date: {}", 
                    train.getTrainId(), date, e);
            throw new RuntimeException("Failed to initialize train schedule", e);
        }
    }
    
    /**
     * Get all schedules for a train on a specific date
     */
    public List<TrainSchedule> getSchedulesByTrainAndDate(Train train, LocalDate date) {
        return trainScheduleRepository.findByTrainAndDate(train, date);
    }
    
    /**
     * Update seat array for a schedule
     */
    @Transactional
    public void updateSeatArray(TrainSchedule schedule, List<Integer> newSeatArray) {
        try {
            String seatArrayJson = objectMapper.writeValueAsString(newSeatArray);
            schedule.setSeatArray(seatArrayJson);
            trainScheduleRepository.save(schedule);
        } catch (Exception e) {
            log.error("Error updating seat array for Schedule ID: {}", schedule.getScheduleId(), e);
            throw new RuntimeException("Failed to update seat array", e);
        }
    }
    
    /**
     * Get seat array as List<Integer>
     */
    public List<Integer> getSeatArrayAsList(TrainSchedule schedule) {
        try {
            return objectMapper.readValue(
                    schedule.getSeatArray(),
                    new TypeReference<List<Integer>>() {}
            );
        } catch (Exception e) {
            log.error("Error parsing seat array for Schedule ID: {}", schedule.getScheduleId(), e);
            throw new RuntimeException("Failed to parse seat array", e);
        }
    }
}
