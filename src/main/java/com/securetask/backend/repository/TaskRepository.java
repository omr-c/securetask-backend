package com.securetask.backend.repository;

import com.securetask.backend.model.Task;
import com.securetask.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Solo recupera las tareas que pertenecen al usuario autenticado
    List<Task> findByUser(User user);
}