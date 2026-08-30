package hr.algebra.FitBuddy.repository;

import hr.algebra.FitBuddy.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SessionRepository extends JpaRepository<Session, Long> {
    List<Session> findAllByOrderByStartTimeAsc();

    List<Session> findByStartTimeBetweenOrderByStartTimeAsc(LocalDateTime from, LocalDateTime to);
}
