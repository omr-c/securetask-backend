package com.securetask.backend.repository;

import com.securetask.backend.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Spring buscara dentro del objeto 'user' la propiedad 'id'
    List<Task> findByUserId(Long userId);

    // NOTA: Si lo anterior sigue marcando rojo en tu IDE,
    // puedes usar esta alternativa que es mas explicita:
    // List<Task> findByUser_Id(Long userId);
}