package com.trainbooking.repository;

import com.trainbooking.entity.Booking;
import com.trainbooking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByUser(User user);
    
    @Query("SELECT b FROM Booking b WHERE b.user.userId = :userId ORDER BY b.bookingId DESC")
    List<Booking> findByUserIdOrderByBookingIdDesc(@Param("userId") Long userId);
    
    @Query("SELECT b FROM Booking b WHERE b.user.userId = :userId AND b.schedule.date = :date")
    List<Booking> findByUserIdAndDate(@Param("userId") Long userId, @Param("date") LocalDate date);
}
