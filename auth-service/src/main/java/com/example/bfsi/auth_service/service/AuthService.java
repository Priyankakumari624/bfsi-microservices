package com.example.bfsi.auth_service.service;

import com.example.bfsi.auth_service.model.User;
import com.example.bfsi.auth_service.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // USED BY PROFILE FUNCTION
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    // REGISTER NEW USER
    public User register(User user) {
        // encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        return userRepository.save(user);
    }

    // LOGIN
    public User login(String username, String rawPassword) {
        Optional<User> existing = userRepository.findByUsername(username);

        if (existing.isPresent()) {
            User user = existing.get();

            // match encoded password
            if (passwordEncoder.matches(rawPassword, user.getPassword())) {
                return user;
            }
        }
        return null; // invalid login
    }

}
