package com.gym.GYMApplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gym.GYMApplication.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
}
