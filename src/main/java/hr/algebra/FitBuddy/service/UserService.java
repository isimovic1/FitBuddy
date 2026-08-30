package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.model.Role;
import hr.algebra.FitBuddy.model.User;
import hr.algebra.FitBuddy.repository.RoleRepository;
import hr.algebra.FitBuddy.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public List<User> getAllMembers() {
        return userRepository.findAll().stream()
                .filter(u -> u.getRoles().stream().anyMatch(r -> r.getName().equals("MEMBER")))
                .toList();
    }

    public User get(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Cannot find user with id: " + id));
    }

    public void createMember(String username, String email, String password) {
        Role memberRole = roleRepository.findByName("MEMBER").orElseThrow(() -> new IllegalArgumentException("Cannot find member with name: " + username));

        User user = new User(null, username, email, passwordEncoder.encode(password), new ArrayList<>(List.of(memberRole)));
        userRepository.save(user);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
