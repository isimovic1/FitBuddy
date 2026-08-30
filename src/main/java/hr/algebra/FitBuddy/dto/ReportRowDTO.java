package hr.algebra.FitBuddy.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ReportRowDTO {

    private LocalDateTime startTime;
    private String trainingType;
    private String room;
    private int capacity;
    private long booked;
    private BigDecimal revenue;
}
