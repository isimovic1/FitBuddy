package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.model.Reservation;
import hr.algebra.FitBuddy.model.ReservationStatus;
import hr.algebra.FitBuddy.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReminderService {

    private static final Logger log = LoggerFactory.getLogger(ReminderService.class);

    private final ReservationRepository repository;

    @Scheduled(fixedRate = 60000)
    public void checkUpcomingSession() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime inOneHour = now.plusHours(1);

        List<Reservation> upcoming = repository.findByStatusAndSessionStartTimeBetween(ReservationStatus.ACTIVE, now, inOneHour);
        for (Reservation r : upcoming) {
            sendReminder(r);
        }
    }

    @Async
    public void sendReminder(Reservation reservation) {
        String username = reservation.getMember().getUsername();
        String session = reservation.getSession().getTrainingType().getName();
        LocalDateTime start = reservation.getSession().getStartTime();

        log.info("[ASYNC REMINDER] User '{}' has a upcoming session '{}' at {} (thread: {})", username, session, start, Thread.currentThread().getName());
    }

}
