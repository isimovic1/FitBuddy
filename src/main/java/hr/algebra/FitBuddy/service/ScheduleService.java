package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.model.Session;
import hr.algebra.FitBuddy.repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final SessionRepository sessionRepository;

    public List<Session> getAllSessions() {
        return sessionRepository.findAllByOrderByStartTimeAsc();
    }
}
