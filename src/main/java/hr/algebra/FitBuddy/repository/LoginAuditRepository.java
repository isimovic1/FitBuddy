package hr.algebra.FitBuddy.repository;

import hr.algebra.FitBuddy.model.LoginAudit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoginAuditRepository extends JpaRepository<LoginAudit, Long> {

    List<LoginAudit> findAllByOrderByLoginTimeDesc();
}
