package com.Resume_Project.My_Cricket_Application.repository;

import com.Resume_Project.My_Cricket_Application.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}