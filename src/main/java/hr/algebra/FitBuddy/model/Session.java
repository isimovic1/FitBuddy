package hr.algebra.FitBuddy.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "SESSIONS")
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "TRAINING_TYPE_ID")
    private TrainingType trainingType;

    @ManyToOne(optional = false)
    @JoinColumn(name = "TRAINER_ID")
    private Trainer trainer;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ROOM_ID")
    private Room room;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @Column(nullable = false)
    private int capacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SessionType sessionType;
}
