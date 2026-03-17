package com.securetask.backend.repository;

import com.securetask.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Metodo fundamental para buscar al usuario por su email durante el Login
    Optional<User> findByEmail(String email);
}