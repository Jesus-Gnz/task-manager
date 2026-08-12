package com.proyecto.tareas.Controllers;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.proyecto.tareas.Model.TaskModel;
import com.proyecto.tareas.Service.TaskService;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/tasks")
public class TaskController {
    
    private final TaskService taskService;
    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }
    @PostMapping()
    public TaskModel createTask (@RequestBody TaskModel task){
        return taskService.createTask(task);
    }

    @GetMapping()
    public List<TaskModel> getAllTasks(){
        return taskService.getAllTasks();
    }

    @GetMapping("/user/{userId}")
    public List<TaskModel> getTasksByUserId(@PathVariable Long userId){
        return taskService.getTasksByUserId(userId);
    }

    @GetMapping("/{id}")
    public TaskModel getTaskById (@PathVariable Long id){
        return taskService.getTaskById(id);
    }
    @PutMapping("/{id}")
    public TaskModel updateTask(@PathVariable Long id, @RequestBody TaskModel taskUpdate){
        return taskService.updateTask(id, taskUpdate);
    }
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
    }

}