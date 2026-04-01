package com.securetask.backend.repository;

import com.securetask.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    // NUEVO: Para validar si el email ya esta en uso
    boolean existsByEmail(String email);
}