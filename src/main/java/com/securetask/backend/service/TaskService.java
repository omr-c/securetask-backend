package com.securetask.backend.service;

import com.securetask.backend.model.Task;
import com.securetask.backend.model.User;
import com.securetask.backend.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    // Metodo auxiliar para obtener el usuario autenticado
    private User getCurrentUser() {
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    public List<Task> getTasksByUser() {
        return taskRepository.findByUserId(getCurrentUser().getId());
    }

    public Task saveTask(Task task) {
        task.setUser(getCurrentUser());
        return taskRepository.save(task);
    }

    // UPDATE con validacion de dueño
    public Task updateTask(Long id, Task details) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        // VALIDACION: ¿La tarea pertenece al usuario logueado?
        if (!task.getUser().getId().equals(getCurrentUser().getId())) {
            throw new AccessDeniedException("No tienes permiso para editar esta tarea");
        }

        task.setTitle(details.getTitle());
        task.setDescription(details.getDescription());
        task.setStatus(details.getStatus());

        return taskRepository.save(task);
    }

    // DELETE con validacion de dueño
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        // VALIDACION: ¿La tarea pertenece al usuario logueado?
        if (!task.getUser().getId().equals(getCurrentUser().getId())) {
            throw new AccessDeniedException("No tienes permiso para eliminar esta tarea");
        }

        taskRepository.delete(task);
    }
}