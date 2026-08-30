package hr.algebra.FitBuddy.repository;

import hr.algebra.FitBuddy.model.Reservation;
import hr.algebra.FitBuddy.model.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByMemberUsernameOrderByCreatedAtDesc(String username);

    long countBySessionIdAndStatus(Long sessionId, ReservationStatus status);

    boolean existsBySessionIdAndMemberUsernameAndStatus(Long sessionId, String username, ReservationStatus status);

    List<Reservation> findByMemberUsernameAndStatus(String username, ReservationStatus status);

    List<Reservation> findByStatusAndSessionStartTimeBetween(ReservationStatus status, LocalDateTime from, LocalDateTime to);
}
