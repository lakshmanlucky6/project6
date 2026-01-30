package com.trainbooking.repository;

import com.trainbooking.entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TrainRepository extends JpaRepository<Train, Long> {
    
    @Query("SELECT t FROM Train t WHERE t.source = :source AND t.destination = :destination " +
           "AND t.runningDays LIKE CONCAT('%', :day, '%')")
    List<Train> findBySourceDestinationAndRunningDay(
            @Param("source") String source,
            @Param("destination") String destination,
            @Param("day") String day
    );
    
    Optional<Train> findByTrainNumber(String trainNumber);
}
