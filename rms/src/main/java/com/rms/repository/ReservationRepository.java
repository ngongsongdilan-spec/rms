package com.rms.repository;

import com.rms.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByStatus(String status);

    @Query("SELECT r FROM Reservation r WHERE r.date = :date AND r.time = :time AND r.status != 'CANCELLED'")
    List<Reservation> findByDateTime(@Param("date") String date, @Param("time") String time);
}
