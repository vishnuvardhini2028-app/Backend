package com.example.cocoland.reop;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.cocoland.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}