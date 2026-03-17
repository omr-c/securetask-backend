package com.securetask.backend.service;

import com.securetask.backend.dto.TaskRequest;
import com.securetask.backend.model.Task;
import com.securetask.backend.model.User;
import com.securetask.backend.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Task createTask(TaskRequest request) {
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus())
                .user(currentUser)
                .build();

        return taskRepository.save(task);
    }

    public List<Task> getAllMyTasks() {
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return taskRepository.findByUser(currentUser);
    }

    public void deleteTask(Long id) {
        User currentUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        // Validacion de propiedad
        if (!task.getUser().getId().equals(currentUser.getId())) {
            throw new RuntimeException("No tienes permiso para borrar esta tarea");
        }

        taskRepository.delete(task);
    }
}