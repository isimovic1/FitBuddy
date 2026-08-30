package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.model.Reservation;
import hr.algebra.FitBuddy.model.ReservationStatus;
import hr.algebra.FitBuddy.model.Session;
import hr.algebra.FitBuddy.model.User;
import hr.algebra.FitBuddy.repository.ReservationRepository;
import hr.algebra.FitBuddy.repository.SessionRepository;
import hr.algebra.FitBuddy.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final SessionRepository sessionRepository;
    private final UserRepository userRepository;

    @Value("${fitbuddy.cancel-window-hours}")
    private int cancelWindowHours;

    public List<Reservation> getMyReservations(String username) {
        return reservationRepository.findByMemberUsernameOrderByCreatedAtDesc(username);
    }

    @Transactional
    public void book(Long sessionId, String username) {
        Session session = sessionRepository.findById(sessionId).orElseThrow(() -> new IllegalArgumentException("Session not found: " + sessionId));
        User member = userRepository.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("User not found: " + username));

        validateBooking(session, username);

        Reservation reservation = new Reservation(null, member, session, LocalDateTime.now(), ReservationStatus.ACTIVE);
        reservationRepository.save(reservation);
    }

    @Transactional
    public void cancel(Long reservationId, String username) {
        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow(() -> new IllegalArgumentException("Reservation not found: " + reservationId));

        if (!reservation.getMember().getUsername().equals(username)) {
            throw new IllegalStateException("You can only cancel your own reservations");
        }

        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new IllegalStateException("Reservation is already cancelled");
        }

        LocalDateTime deadline = reservation.getSession().getStartTime().minusHours(cancelWindowHours);

        if (LocalDateTime.now().isAfter(deadline)) {
            throw new IllegalStateException("Reservations can only be cancelled at least " + cancelWindowHours + "h before the session");
        }

        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
    }

    private void validateBooking(Session session, String username) {
        if (session.getStartTime().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("Cannot book a session in the past");
        }
        if (reservationRepository.existsBySessionIdAndMemberUsernameAndStatus(session.getId(), username, ReservationStatus.ACTIVE)) {
            throw new IllegalStateException("You already have a reservation for this session");
        }
        long active = reservationRepository.countBySessionIdAndStatus(session.getId(), ReservationStatus.ACTIVE);
        if (active >= session.getCapacity()) {
            throw new IllegalStateException("This session is full");
        }
        if (hasOverlap(session, username)) {
            throw new IllegalStateException("You already have another session at the time ");
        }
    }

    private boolean hasOverlap(Session session, String username) {
        List<Reservation> active = reservationRepository.findByMemberUsernameAndStatus(username, ReservationStatus.ACTIVE);

        for (Reservation r : active) {
            Session existing = r.getSession();
            boolean overlap = session.getStartTime().isBefore(existing.getEndTime()) && existing.getStartTime().isBefore(session.getEndTime());

            if (overlap) {
                return true;
            }
        }
        return false;
    }
}
