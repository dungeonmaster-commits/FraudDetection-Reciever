package com.nikhil.fraud_detection.repository;

import com.nikhil.fraud_detection.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
// placeholder
