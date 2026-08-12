package com.proyecto.tareas.Repository;
import com.proyecto.tareas.Model.TaskModel;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<TaskModel, Long> {
    List<TaskModel> findByUserId(Long userId);

}
