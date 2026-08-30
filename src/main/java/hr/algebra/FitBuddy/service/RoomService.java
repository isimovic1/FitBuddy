package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.model.Room;
import hr.algebra.FitBuddy.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository repository;

    public List<Room> getAll() {
        return repository.findAll();
    }

    public Room get(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Room not found: " + id));
    }

    public Room save(Room room) {
        return repository.save(room);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
