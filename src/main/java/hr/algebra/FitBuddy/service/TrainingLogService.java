package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.model.TrainingLog;
import hr.algebra.FitBuddy.model.User;
import hr.algebra.FitBuddy.repository.TrainingLogRepository;
import hr.algebra.FitBuddy.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class TrainingLogService {

    private final TrainingLogRepository trainingLogRepository;
    private final UserRepository userRepository;

    public List<TrainingLog> getMyLogs(String username) {
        return trainingLogRepository.findByMemberUsernameOrderByDateDesc(username);
    }

    public void addLog(String username, LocalDate date, String note) {
        User member = userRepository.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("User not found " + username));

        TrainingLog trainingLog = new TrainingLog(null, member, date, note, null);
        trainingLogRepository.save(trainingLog);
    }

    public Map<String, Long> getMonthlyStats(String username) {
        List<TrainingLog> logs = trainingLogRepository.findByMemberUsernameOrderByDateDesc(username);
        Map<String, Long> stats = new LinkedHashMap<>();

        for (TrainingLog log : logs) {
            String monthKey = log.getDate().getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH) + " " + log.getDate().getYear();
            stats.merge(monthKey, 1L, Long::sum);
        }
        return stats;
    }
}
