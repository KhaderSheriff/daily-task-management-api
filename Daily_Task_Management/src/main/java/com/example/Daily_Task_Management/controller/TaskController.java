package com.example.Daily_Task_Management.controller;

import com.example.Daily_Task_Management.dto.TaskRequestDto;
import com.example.Daily_Task_Management.dto.TaskResponseDto;
import com.example.Daily_Task_Management.enums.Priority;
import com.example.Daily_Task_Management.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTasks(@Valid @RequestBody TaskRequestDto task){
        TaskResponseDto createdTask = taskService.createdTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getAllTask(@RequestParam(required = false) Priority priority){
        List<TaskResponseDto> taskList = taskService.getAllTask(priority);
        if(taskList.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(taskList);
    }

    @PatchMapping("{id}/complete")
    public ResponseEntity<TaskResponseDto> updateTask(@PathVariable Long id){
        return ResponseEntity.ok(taskService.markTaskCompleted(id));
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        taskService.deletetask(id);
    }
}
