package hr.algebra.FitBuddy.repository;

import hr.algebra.FitBuddy.model.TrainingLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TrainingLogRepository extends JpaRepository<TrainingLog, Long> {
    List<TrainingLog> findByMemberUsernameOrderByDateDesc(String username);

    List<TrainingLog> findByMemberUsernameAndDateBetween(String memberUsername, LocalDate dateAfter, LocalDate dateBefore);
}
