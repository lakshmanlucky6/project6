package com.trainbooking.repository;

import com.trainbooking.entity.Train;
import com.trainbooking.entity.TrainSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TrainScheduleRepository extends JpaRepository<TrainSchedule, Long> {
    
    boolean existsByTrainAndDateAndCoachType(Train train, LocalDate date, String coachType);
    
    List<TrainSchedule> findByTrainAndDate(Train train, LocalDate date);
    
    @Query("SELECT ts FROM TrainSchedule ts WHERE ts.train.trainId = :trainId AND ts.date = :date")
    List<TrainSchedule> findByTrainIdAndDate(@Param("trainId") Long trainId, @Param("date") LocalDate date);
    
    Optional<TrainSchedule> findByScheduleId(Long scheduleId);
    
    @Query("SELECT ts FROM TrainSchedule ts WHERE ts.train.trainId = :trainId AND ts.date = :date AND ts.coachType = :coachType")
    Optional<TrainSchedule> findByTrainIdAndDateAndCoachType(
            @Param("trainId") Long trainId,
            @Param("date") LocalDate date,
            @Param("coachType") String coachType
    );
}
