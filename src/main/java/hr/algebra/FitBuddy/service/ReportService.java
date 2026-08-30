package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.dto.ReportRowDTO;
import hr.algebra.FitBuddy.model.ReservationStatus;
import hr.algebra.FitBuddy.model.Session;
import hr.algebra.FitBuddy.repository.ReservationRepository;
import hr.algebra.FitBuddy.repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final SessionRepository sessionRepository;
    private final ReservationRepository reservationRepository;

    public List<ReportRowDTO> generateReport(LocalDateTime from, LocalDateTime to) {
        List<Session> sessions = sessionRepository.findByStartTimeBetweenOrderByStartTimeAsc(from, to);
        List<ReportRowDTO> rows = new ArrayList<>();

        for (Session s : sessions) {
            long booked = reservationRepository.countBySessionIdAndStatus(s.getId(), ReservationStatus.ACTIVE);
            BigDecimal revenue = s.getTrainingType().getPrice().multiply(BigDecimal.valueOf(booked));

            rows.add(new ReportRowDTO(
                    s.getStartTime(),
                    s.getTrainingType().getName(),
                    s.getRoom().getName(),
                    s.getCapacity(),
                    booked,
                    revenue
            ));
        }
        return rows;
    }

    public BigDecimal totalRevenue(List<ReportRowDTO> rows) {
        return rows.stream()
                .map(ReportRowDTO::getRevenue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
