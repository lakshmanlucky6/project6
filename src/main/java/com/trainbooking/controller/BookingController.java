package com.trainbooking.controller;

import com.trainbooking.dto.ApiResponse;
import com.trainbooking.dto.BookingRequest;
import com.trainbooking.dto.BookingResponse;
import com.trainbooking.service.BookingService;
import com.trainbooking.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@Tag(name = "Bookings", description = "Booking management APIs")
public class BookingController {
    
    private final BookingService bookingService;
    private final UserService userService;
    
    public BookingController(BookingService bookingService, UserService userService) {
        this.bookingService = bookingService;
        this.userService = userService;
    }
    
    @PostMapping
    @Operation(summary = "Create a new booking", description = "Book tickets for passengers on a train schedule")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<ApiResponse<BookingResponse>> createBooking(
            @Valid @RequestBody BookingRequest request,
            Authentication authentication) {
        
        Long userId = userService.getUserIdByUsername(authentication.getName());
        BookingResponse response = bookingService.createBooking(userId, request);
        return ResponseEntity.ok(ApiResponse.success("Booking created successfully", response));
    }
    
    @GetMapping
    @Operation(summary = "Get user bookings", description = "Get all bookings for the authenticated user")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> getUserBookings(Authentication authentication) {
        Long userId = userService.getUserIdByUsername(authentication.getName());
        List<BookingResponse> bookings = bookingService.getUserBookings(userId);
        return ResponseEntity.ok(ApiResponse.success(bookings));
    }
    
    @GetMapping("/{bookingId}")
    @Operation(summary = "Get booking by ID", description = "Get details of a specific booking")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<ApiResponse<BookingResponse>> getBookingById(
            @PathVariable Long bookingId,
            Authentication authentication) {
        
        Long userId = userService.getUserIdByUsername(authentication.getName());
        BookingResponse booking = bookingService.getBookingById(bookingId, userId);
        return ResponseEntity.ok(ApiResponse.success(booking));
    }
    
    @PutMapping("/{bookingId}/cancel")
    @Operation(summary = "Cancel booking", description = "Cancel a booking and free up the seats")
    @SecurityRequirement(name = "bearerAuth")
    public ResponseEntity<ApiResponse<BookingResponse>> cancelBooking(
            @PathVariable Long bookingId,
            Authentication authentication) {
        
        Long userId = userService.getUserIdByUsername(authentication.getName());
        BookingResponse response = bookingService.cancelBooking(bookingId, userId);
        return ResponseEntity.ok(ApiResponse.success("Booking cancelled successfully", response));
    }
}
