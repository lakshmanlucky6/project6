package com.trainbooking.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trainbooking.dto.ApiResponse;
import com.trainbooking.dto.ScheduleResponse;
import com.trainbooking.dto.TrainResponse;
import com.trainbooking.dto.TrainSearchRequest;
import com.trainbooking.entity.Train;
import com.trainbooking.entity.TrainSchedule;
import com.trainbooking.service.SeatAllocationService;
import com.trainbooking.service.TrainSearchService;
import com.trainbooking.service.TrainScheduleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/trains")
@Tag(name = "Trains", description = "Train search and schedule APIs")
public class TrainController {
    
    private final TrainSearchService trainSearchService;
    private final TrainScheduleService trainScheduleService;
    private final SeatAllocationService seatAllocationService;
    private final ObjectMapper objectMapper;
    
    public TrainController(TrainSearchService trainSearchService, TrainScheduleService trainScheduleService, 
                          SeatAllocationService seatAllocationService, ObjectMapper objectMapper) {
        this.trainSearchService = trainSearchService;
        this.trainScheduleService = trainScheduleService;
        this.seatAllocationService = seatAllocationService;
        this.objectMapper = objectMapper;
    }
    
    @PostMapping("/search")
    @Operation(summary = "Search trains", description = "Search trains by source, destination, and date. Automatically initializes schedules if they don't exist.")
    public ResponseEntity<ApiResponse<List<TrainResponse>>> searchTrains(@Valid @RequestBody TrainSearchRequest request) {
        List<Train> trains = trainSearchService.searchTrains(
                request.getSource(),
                request.getDestination(),
                request.getDate()
        );
        
        List<TrainResponse> trainResponses = trains.stream()
                .map(train -> mapToTrainResponse(train, request.getDate()))
                .collect(Collectors.toList());
        
        // Sort by departure time (arrivalTime)
        trainResponses.sort((t1, t2) -> t1.getArrivalTime().compareTo(t2.getArrivalTime()));
        
        return ResponseEntity.ok(ApiResponse.success(trainResponses));
    }
    
    @GetMapping("/{trainId}/schedules")
    @Operation(summary = "Get train schedules", description = "Get all schedules for a train on a specific date")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<ApiResponse<List<ScheduleResponse>>> getTrainSchedules(
            @PathVariable Long trainId,
            @RequestParam String date) {
        
        java.time.LocalDate localDate = java.time.LocalDate.parse(date);
        List<TrainSchedule> schedules = trainSearchService.getTrainSchedules(trainId, localDate);
        
        List<ScheduleResponse> scheduleResponses = schedules.stream()
                .map(this::mapToScheduleResponse)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success(scheduleResponses));
    }
    
    private TrainResponse mapToTrainResponse(Train train, java.time.LocalDate date) {
        try {
            List<com.trainbooking.dto.CategoryDTO> categories = objectMapper.readValue(
                    train.getCategories(),
                    new TypeReference<List<com.trainbooking.dto.CategoryDTO>>() {}
            );
            
            List<TrainSchedule> schedules = trainScheduleService.getSchedulesByTrainAndDate(
                    train,
                    date
            );
            
            List<ScheduleResponse> scheduleResponses = schedules.stream()
                    .map(this::mapToScheduleResponse)
                    .collect(Collectors.toList());
            
            return new TrainResponse(
                    train.getTrainId(),
                    train.getTrainNumber(),
                    train.getTrainName(),
                    train.getSource(),
                    train.getDestination(),
                    train.getArrivalTime(),
                    train.getDestinationTime(),
                    train.getRunningDays(),
                    categories,
                    scheduleResponses
            );
        } catch (Exception e) {
            throw new RuntimeException("Error mapping train to response", e);
        }
    }
    
    private ScheduleResponse mapToScheduleResponse(TrainSchedule schedule) {
        try {
            int availableSeats = seatAllocationService.getAvailableSeatCount(schedule);
            
            List<Integer> seatArray = seatAllocationService.getSeatArrayAsList(schedule);
            int totalSeats = seatArray.size();
            
            // Get fare from categories
            List<com.trainbooking.dto.CategoryDTO> categories = objectMapper.readValue(
                    schedule.getTrain().getCategories(),
                    new TypeReference<List<com.trainbooking.dto.CategoryDTO>>() {}
            );
            
            Integer fare = categories.stream()
                    .filter(cat -> cat.getType().equals(schedule.getCoachType()))
                    .findFirst()
                    .map(com.trainbooking.dto.CategoryDTO::getFare)
                    .orElse(0);
            
            return new ScheduleResponse(
                    schedule.getScheduleId(),
                    schedule.getTrain().getTrainId(),
                    schedule.getDate(),
                    schedule.getCoachType(),
                    availableSeats,
                    totalSeats,
                    fare
            );
        } catch (Exception e) {
            throw new RuntimeException("Error mapping schedule to response", e);
        }
    }
}
