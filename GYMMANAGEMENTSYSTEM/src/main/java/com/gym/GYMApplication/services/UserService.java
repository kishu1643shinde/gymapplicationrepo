package com.gym.GYMApplication.services;

import com.gym.GYMApplication.config.JwtUtil;
import com.gym.GYMApplication.entity.User;
import com.gym.GYMApplication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder encoder;  // FIXED

    // Register User
    public User register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    // Login User
    @Autowired
    private JwtUtil jwtUtil;

    public String login(String email, String password) {

        Optional<User> user = repo.findByEmail(email);

        if (user.isPresent()) {
            boolean match = encoder.matches(password, user.get().getPassword());

            if (match) {
                // generate token
                return jwtUtil.generateToken(email);
            }
        }
        return null;
    }

}
