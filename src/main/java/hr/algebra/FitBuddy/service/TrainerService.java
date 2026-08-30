package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.model.Trainer;
import hr.algebra.FitBuddy.repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainerService {

    private final TrainerRepository trainerRepository;

    public List<Trainer> getAllTrainers() {
        return trainerRepository.findAll();
    }

    public Trainer getTrainer(Long id) {
        return trainerRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Trainer not found!"));
    }

    public Trainer save(Trainer trainer) {
        return trainerRepository.save(trainer);
    }

    public void delete(Long id) {
        trainerRepository.deleteById(id);
    }
}
