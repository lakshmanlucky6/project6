package com.trainbooking.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trainbooking.dto.BookingRequest;
import com.trainbooking.dto.BookingResponse;
import com.trainbooking.dto.PassengerRequest;
import com.trainbooking.dto.PassengerResponse;
import com.trainbooking.entity.Booking;
import com.trainbooking.entity.Passenger;
import com.trainbooking.entity.TrainSchedule;
import com.trainbooking.entity.User;
import com.trainbooking.enums.BookingStatus;
import com.trainbooking.exception.BadRequestException;
import com.trainbooking.exception.ResourceNotFoundException;
import com.trainbooking.repository.BookingRepository;
import com.trainbooking.repository.PassengerRepository;
import com.trainbooking.repository.TrainScheduleRepository;
import com.trainbooking.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {
    
    private static final Logger log = LoggerFactory.getLogger(BookingService.class);
    
    private final BookingRepository bookingRepository;
    private final PassengerRepository passengerRepository;
    private final TrainScheduleRepository trainScheduleRepository;
    private final UserRepository userRepository;
    private final SeatAllocationService seatAllocationService;
    private final ObjectMapper objectMapper;
    
    public BookingService(BookingRepository bookingRepository, PassengerRepository passengerRepository,
                         TrainScheduleRepository trainScheduleRepository, UserRepository userRepository,
                         SeatAllocationService seatAllocationService, ObjectMapper objectMapper) {
        this.bookingRepository = bookingRepository;
        this.passengerRepository = passengerRepository;
        this.trainScheduleRepository = trainScheduleRepository;
        this.userRepository = userRepository;
        this.seatAllocationService = seatAllocationService;
        this.objectMapper = objectMapper;
    }
    
    @Transactional
    public BookingResponse createBooking(Long userId, BookingRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        TrainSchedule schedule = trainScheduleRepository.findById(request.getScheduleId())
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found"));
        
        if (!schedule.getCoachType().equals(request.getCoachType())) {
            throw new BadRequestException("Coach type mismatch");
        }
        
        int numberOfPassengers = request.getPassengers().size();
        
        int availableSeats = seatAllocationService.getAvailableSeatCount(schedule);
        if (availableSeats < numberOfPassengers) {
            throw new BadRequestException("Not enough seats available. Available: " + availableSeats);
        }
        
        List<Integer> allocatedSeats = seatAllocationService.allocateSeats(schedule, numberOfPassengers);
        BigDecimal totalFare = calculateTotalFare(schedule, numberOfPassengers);
        
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSchedule(schedule);
        try {
            booking.setBookedSeats(objectMapper.writeValueAsString(allocatedSeats));
        } catch (JsonProcessingException e) {
            log.error("Error serializing booked seats", e);
            throw new RuntimeException("Error creating booking", e);
        }
        booking.setTotalFare(totalFare);
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        
        // Save booking first
        Booking savedBooking = bookingRepository.save(booking);
        
        // Use a final reference for the lambda to avoid the "effectively final" error
        final Booking finalBooking = savedBooking;
        
        List<Passenger> passengers = request.getPassengers().stream()
                .map(passengerRequest -> {
                    Passenger passenger = new Passenger();
                    passenger.setBooking(finalBooking); // Use final reference here
                    passenger.setName(passengerRequest.getName());
                    passenger.setAge(passengerRequest.getAge());
                    passenger.setGender(passengerRequest.getGender());
                    return passenger;
                })
                .collect(Collectors.toList());
        
        passengerRepository.saveAll(passengers);
        
        log.info("Booking created successfully. Booking ID: {}, User ID: {}", savedBooking.getBookingId(), userId);
        
        return mapToBookingResponse(savedBooking);
    }
    
    public List<BookingResponse> getUserBookings(Long userId) {
        List<Booking> bookings = bookingRepository.findByUserIdOrderByBookingIdDesc(userId);
        return bookings.stream()
                .map(this::mapToBookingResponse)
                .collect(Collectors.toList());
    }
    
    public BookingResponse getBookingById(Long bookingId, Long userId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        
        if (!booking.getUser().getUserId().equals(userId)) {
            throw new BadRequestException("You don't have permission to access this booking");
        }
        
        return mapToBookingResponse(booking);
    }
    
    @Transactional
    public BookingResponse cancelBooking(Long bookingId, Long userId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        
        if (!booking.getUser().getUserId().equals(userId)) {
            throw new BadRequestException("You don't have permission to cancel this booking");
        }
        
        if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
            throw new BadRequestException("Booking is already cancelled");
        }
        
        try {
            List<Integer> bookedSeats = objectMapper.readValue(
                    booking.getBookedSeats(),
                    new TypeReference<List<Integer>>() {}
            );
            
            List<Integer> seatArray = seatAllocationService.getSeatArrayAsList(booking.getSchedule());
            for (Integer seatIndex : bookedSeats) {
                seatArray.set(seatIndex, 1); 
            }
            
            String updatedSeatArrayJson = objectMapper.writeValueAsString(seatArray);
            booking.getSchedule().setSeatArray(updatedSeatArrayJson);
            trainScheduleRepository.save(booking.getSchedule());
        } catch (Exception e) {
            log.error("Error freeing seats for booking ID: {}", bookingId, e);
        }
        
        booking.setBookingStatus(BookingStatus.CANCELLED);
        booking = bookingRepository.save(booking);
        
        log.info("Booking cancelled. Booking ID: {}", bookingId);
        
        return mapToBookingResponse(booking);
    }
    
    private BigDecimal calculateTotalFare(TrainSchedule schedule, int numberOfPassengers) {
        try {
            List<com.trainbooking.dto.CategoryDTO> categories = objectMapper.readValue(
                    schedule.getTrain().getCategories(),
                    new TypeReference<List<com.trainbooking.dto.CategoryDTO>>() {}
            );
            
            Integer fare = categories.stream()
                    .filter(cat -> cat.getType().equals(schedule.getCoachType()))
                    .findFirst()
                    .map(com.trainbooking.dto.CategoryDTO::getFare)
                    .orElseThrow(() -> new BadRequestException("Fare not found for coach type: " + schedule.getCoachType()));
            
            return BigDecimal.valueOf(fare * numberOfPassengers);
        } catch (Exception e) {
            log.error("Error calculating fare", e);
            throw new BadRequestException("Error calculating fare");
        }
    }
    
    private BookingResponse mapToBookingResponse(Booking booking) {
        try {
            List<Integer> bookedSeats = objectMapper.readValue(
                    booking.getBookedSeats(),
                    new TypeReference<List<Integer>>() {}
            );
            
            List<PassengerResponse> passengers = passengerRepository.findByBooking(booking).stream()
                    .map(p -> new PassengerResponse(
                            p.getPassengerId(),
                            p.getName(),
                            p.getAge(),
                            p.getGender()
                    ))
                    .collect(Collectors.toList());
            
            return new BookingResponse(
                    booking.getBookingId(),
                    booking.getUser().getUserId(),
                    booking.getSchedule().getTrain().getTrainId(),
                    booking.getSchedule().getTrain().getTrainNumber(),
                    booking.getSchedule().getTrain().getTrainName(),
                    booking.getSchedule().getTrain().getSource(),
                    booking.getSchedule().getTrain().getDestination(),
                    booking.getSchedule().getDate(),
                    booking.getSchedule().getCoachType(),
                    bookedSeats,
                    booking.getTotalFare(),
                    booking.getBookingStatus().name(),
                    passengers
            );
        } catch (Exception e) {
            log.error("Error mapping booking to response", e);
            throw new RuntimeException("Error mapping booking response");
        }
    }
}