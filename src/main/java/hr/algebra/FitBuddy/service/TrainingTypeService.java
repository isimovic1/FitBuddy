package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.model.TrainingType;
import hr.algebra.FitBuddy.repository.TrainingTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainingTypeService {

    private final TrainingTypeRepository repository;

    public List<TrainingType> getAll() {
        return repository.findAll();
    }

    public TrainingType get(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Training type not found: " + id));
    }

    public TrainingType save(TrainingType type) {
        return repository.save(type);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
