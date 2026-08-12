package com.proyecto.tareas.Service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.tareas.DTOs.TaskModelDTO;
import com.proyecto.tareas.Exceptions.ResourceNotFoundException;
import com.proyecto.tareas.Model.TaskModel;
import com.proyecto.tareas.Repository.TaskRepository;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskModel createTask(TaskModelDTO task){
        TaskModel taskModel = new TaskModel();
        taskModel.setName(task.getName());
        taskModel.setDescription(task.getDescription());
        taskModel.setStatus(task.getStatus());
        return taskRepository.save(taskModel);
    }
    public List<TaskModel> getTasksByUserId(Long userId){
        return taskRepository.findByUserId(userId);
    }
    public List<TaskModel> getAllTasks(){
        return taskRepository.findAll();
    }
    public TaskModel getTaskById(Long id){
        return taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }
    public TaskModel updateTask(Long id, TaskModelDTO taskUpdate){
        TaskModel task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        task.setName(taskUpdate.getName());
        task.setDescription(taskUpdate.getDescription());
        task.setStatus(taskUpdate.getStatus());
        return taskRepository.save(task);
    }
    public void deleteTask(Long id){
        TaskModel task = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        taskRepository.delete(task);
    }
}
