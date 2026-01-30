package com.trainbooking.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trainbooking.entity.TrainSchedule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatAllocationService {
    
    private static final Logger log = LoggerFactory.getLogger(SeatAllocationService.class);
    
    private final ObjectMapper objectMapper;
    
    public SeatAllocationService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    
    /**
     * Dynamic Seat Allocation Logic
     * Allocates seats for a group of passengers, trying to keep them together
     * Returns list of allocated seat indices
     */
    public List<Integer> allocateSeats(TrainSchedule schedule, int numberOfSeats) {
        try {
            // Get current seat array
            List<Integer> seatArray = objectMapper.readValue(
                    schedule.getSeatArray(),
                    new TypeReference<List<Integer>>() {}
            );
            
            List<Integer> allocatedSeats = new ArrayList<>();
            
            // First, try to find consecutive seats
            List<Integer> consecutiveSeats = findConsecutiveSeats(seatArray, numberOfSeats);
            
            if (!consecutiveSeats.isEmpty()) {
                // Allocate consecutive seats
                for (Integer index : consecutiveSeats) {
                    seatArray.set(index, 0); // 0 = Booked
                    allocatedSeats.add(index);
                }
            } else {
                // If consecutive seats not available, allocate closest available seats
                allocatedSeats = allocateClosestSeats(seatArray, numberOfSeats);
            }
            
            // Update the seat array in the schedule
            String updatedSeatArrayJson = objectMapper.writeValueAsString(seatArray);
            schedule.setSeatArray(updatedSeatArrayJson);
            
            log.info("Allocated {} seats for Schedule ID: {}, Seat indices: {}", 
                    numberOfSeats, schedule.getScheduleId(), allocatedSeats);
            
            return allocatedSeats;
            
        } catch (Exception e) {
            log.error("Error allocating seats for Schedule ID: {}", schedule.getScheduleId(), e);
            throw new RuntimeException("Failed to allocate seats", e);
        }
    }
    
    /**
     * Find consecutive empty seats (1s) in the seat array
     */
    private List<Integer> findConsecutiveSeats(List<Integer> seatArray, int count) {
        List<Integer> consecutiveSeats = new ArrayList<>();
        
        for (int i = 0; i <= seatArray.size() - count; i++) {
            boolean allEmpty = true;
            for (int j = 0; j < count; j++) {
                if (seatArray.get(i + j) != 1) { // Not empty
                    allEmpty = false;
                    break;
                }
            }
            
            if (allEmpty) {
                for (int j = 0; j < count; j++) {
                    consecutiveSeats.add(i + j);
                }
                return consecutiveSeats;
            }
        }
        
        return consecutiveSeats; // Empty if not found
    }
    
    /**
     * Allocate the closest available seats when consecutive seats are not available
     */
    private List<Integer> allocateClosestSeats(List<Integer> seatArray, int count) {
        List<Integer> allocatedSeats = new ArrayList<>();
        int allocated = 0;
        
        // Find the first available seat
        int startIndex = -1;
        for (int i = 0; i < seatArray.size(); i++) {
            if (seatArray.get(i) == 1) { // Empty seat
                startIndex = i;
                break;
            }
        }
        
        if (startIndex == -1) {
            throw new RuntimeException("No available seats");
        }
        
        // Allocate seats starting from the first available, trying to keep them close
        int currentIndex = startIndex;
        while (allocated < count && currentIndex < seatArray.size()) {
            if (seatArray.get(currentIndex) == 1) {
                seatArray.set(currentIndex, 0); // Mark as booked
                allocatedSeats.add(currentIndex);
                allocated++;
            }
            currentIndex++;
        }
        
        if (allocated < count) {
            // If we couldn't allocate enough seats, revert changes
            for (Integer index : allocatedSeats) {
                seatArray.set(index, 1);
            }
            throw new RuntimeException("Not enough available seats");
        }
        
        return allocatedSeats;
    }
    
    /**
     * Get available seat count for a schedule
     */
    public int getAvailableSeatCount(TrainSchedule schedule) {
        try {
            List<Integer> seatArray = objectMapper.readValue(
                    schedule.getSeatArray(),
                    new TypeReference<List<Integer>>() {}
            );
            
            return (int) seatArray.stream()
                    .filter(seat -> seat == 1) // Count empty seats
                    .count();
        } catch (Exception e) {
            log.error("Error counting available seats for Schedule ID: {}", schedule.getScheduleId(), e);
            return 0;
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
