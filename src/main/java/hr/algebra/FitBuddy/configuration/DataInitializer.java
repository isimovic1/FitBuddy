package hr.algebra.FitBuddy.configuration;

import hr.algebra.FitBuddy.model.*;
import hr.algebra.FitBuddy.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final TrainerRepository trainerRepository;
    private final RoomRepository roomRepository;
    private final TrainingTypeRepository trainingTypeRepository;
    private final SessionRepository sessionRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seedDatabase() {
        return args -> {
            if (roleRepository.count() == 0) {
                seedUsers();
            }
            if (trainerRepository.count() == 0) {
                seedCatalog();
            }
        };
    }

    private void seedUsers() {
        Role adminRole = roleRepository.save(new Role(null, "ADMIN"));
        Role memberRole = roleRepository.save(new Role(null, "MEMBER"));

        User admin = new User(null, "admin", "admin@gmail.com",
                passwordEncoder.encode("password"),
                new ArrayList<>(List.of(adminRole)));

        User member = new User(null, "member", "member@gmail.com",
                passwordEncoder.encode("password"),
                new ArrayList<>(List.of(memberRole)));

        userRepository.save(admin);
        userRepository.save(member);
    }

    private void seedCatalog() {
        Trainer trainer1 = trainerRepository.save(new Trainer(null, "Marko", "Markovic", "Pilates, joga", "Certificirani instruktor s 8 godina iskustva"));
        Trainer trainer2 = trainerRepository.save(new Trainer(null, "Josip", "Horvat", "Funcionalni trening", "Profesionalni atleticar"));

        Room room1 = roomRepository.save(new Room(null, "Dvorana A", 20, "Dvorana za grupne treninge"));
        Room room2 = roomRepository.save(new Room(null, "Dvorana B", 5, "Dvorana za individualne treninge"));

        TrainingType trainingType1 = trainingTypeRepository.save(new TrainingType(null, "Joga", "Opustajuci trening fleksibilnosti", 60, new BigDecimal("8.00")));
        TrainingType trainingType2 = trainingTypeRepository.save(new TrainingType(null, "Joga", "Intenzivni intervalni trening", 45, new BigDecimal("10.00")));

        LocalDateTime base = LocalDateTime.now().plusDays(1).withHour(18).withMinute(0).withSecond(0).withNano(0);

        sessionRepository.save(new Session(null, trainingType1, trainer1, room1, base, base.plusMinutes(trainingType1.getDurationMin()), 12, SessionType.GROUP));
        sessionRepository.save(new Session(null, trainingType2, trainer2, room1, base.plusDays(1), base.plusMinutes(trainingType2.getDurationMin()), 12, SessionType.GROUP));
        sessionRepository.save(new Session(null, trainingType1, trainer1, room2, base.plusDays(2), base.plusMinutes(trainingType1.getDurationMin()), 1, SessionType.INDIVIDUAL));
    }

}
