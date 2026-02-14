package com.retailstore.service;

import com.retailstore.dto.UserDTO;
import com.retailstore.entity.Session;
import com.retailstore.entity.User;
import com.retailstore.exception.DuplicateEmailException;
import com.retailstore.exception.InvalidCredentialsException;
import com.retailstore.exception.WeakPasswordException;
import com.retailstore.repository.SessionRepository;
import com.retailstore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.Instant;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SessionRepository sessionRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public void validatePasswordStrength(String password) {
        if (password == null || password.length() < 8
                || !password.matches(".*[A-Z].*")
                || !password.matches(".*[a-z].*")
                || !password.matches(".*[0-9].*")
                || !password.matches(".*[^a-zA-Z0-9].*")) {
            throw new WeakPasswordException("Password does not meet strength requirements");
        }
    }

    @Transactional
    public User register(UserDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }
        validatePasswordStrength(dto.getPassword());

        User u = User.builder()
                .email(dto.getEmail())
                .password(encoder.encode(dto.getPassword()))
                .createdAt(Instant.now())
                .build();

        return userRepository.save(u);
    }

    @Transactional
    public String login(String email, String rawPassword) {
        User u = userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid credentials"));
        if (!encoder.matches(rawPassword, u.getPassword())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }
        String sid = UUID.randomUUID().toString();
        u.setSessionId(sid);
        userRepository.save(u);

        Session s = new Session();
        s.setSessionId(sid);
        s.setUser(u);
        s.setCreatedAt(Instant.now());
        s.setExpiresAt(Instant.now().plusSeconds(60 * 60 * 24));
        sessionRepository.save(s);
        return sid;
    }

    public void logout(String sessionId) {
        sessionRepository.findBySessionId(sessionId).ifPresent(sessionRepository::delete);
    }
}
