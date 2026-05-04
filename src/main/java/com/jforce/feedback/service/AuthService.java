package com.jforce.feedback.service;

import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import com.jforce.feedback.model.AppUser;
import com.jforce.feedback.model.Role;
import com.jforce.feedback.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService implements CommandLineRunner {

    private final UserRepository userRepository;

    public Optional<AppUser> login(String username, String password) {
        return userRepository.findByUsername(username)
                .filter(user -> user.getPassword().equals(password));
    }

    public String register(String username, String email, String password, String confirmPassword) {
        if (username == null || username.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {
            return "All fields are required.";
        }
        if (!password.equals(confirmPassword)) {
            return "Password and confirm password must match.";
        }
        if (userRepository.existsByUsername(username.trim())) {
            return "Username already exists.";
        }
        if (userRepository.existsByEmail(email.trim())) {
            return "Email already exists.";
        }

        AppUser user = new AppUser();
        user.setUsername(username.trim());
        user.setEmail(email.trim());
        user.setPassword(password);
        user.setRole(Role.USER);
        userRepository.save(user);
        return null;
    }

    @Override
    public void run(String... args) {
        createUser("admin", "admin@feedback.com", "admin123", Role.ADMIN);
    }

    private void createUser(String username, String email, String password, Role role) {
        if (!userRepository.existsByUsername(username)) {
            AppUser user = new AppUser();
            user.setUsername(username);
            user.setEmail(email);
            user.setPassword(password);
            user.setRole(role);
            userRepository.save(user);
        }
    }
}
