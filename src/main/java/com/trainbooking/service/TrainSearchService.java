package com.trainbooking.service;

import com.trainbooking.entity.Train;
import com.trainbooking.entity.TrainSchedule;
import com.trainbooking.repository.TrainRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

@Service
public class TrainSearchService {
    
    private static final Logger log = LoggerFactory.getLogger(TrainSearchService.class);
    
    private final TrainRepository trainRepository;
    private final TrainScheduleService trainScheduleService;
    
    public TrainSearchService(TrainRepository trainRepository, TrainScheduleService trainScheduleService) {
        this.trainRepository = trainRepository;
        this.trainScheduleService = trainScheduleService;
    }
    
    /**
     * Search trains by source, destination, and date
     * Automatically initializes train schedules if they don't exist
     */
    @Transactional
    public List<Train> searchTrains(String source, String destination, LocalDate date) {
        // Extract day name from date
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        String dayName = dayOfWeek.getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        
        log.info("Searching trains from {} to {} on {} ({})", source, destination, date, dayName);
        
        // Find trains matching source, destination, and running day
        List<Train> matchingTrains = trainRepository.findBySourceDestinationAndRunningDay(
                source, destination, dayName
        );
        
        // Initialize schedules for each matching train if they don't exist
        for (Train train : matchingTrains) {
            trainScheduleService.initializeTrainScheduleIfNotExists(train, date);
        }
        
        return matchingTrains;
    }
    
    /**
     * Get schedules for a train on a specific date
     */
    public List<TrainSchedule> getTrainSchedules(Long trainId, LocalDate date) {
        Train train = trainRepository.findById(trainId)
                .orElseThrow(() -> new RuntimeException("Train not found with ID: " + trainId));
        
        // Ensure schedules are initialized
        trainScheduleService.initializeTrainScheduleIfNotExists(train, date);
        
        return trainScheduleService.getSchedulesByTrainAndDate(train, date);
    }
}
