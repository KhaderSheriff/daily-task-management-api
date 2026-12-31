package com.example.Daily_Task_Management.service;

import com.example.Daily_Task_Management.dto.TaskRequestDto;
import com.example.Daily_Task_Management.dto.TaskResponseDto;
import com.example.Daily_Task_Management.entity.Task;
import com.example.Daily_Task_Management.enums.Priority;
import com.example.Daily_Task_Management.exception.ResourceNotFoundException;
import com.example.Daily_Task_Management.repostiory.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    public TaskResponseDto createdTask(TaskRequestDto request){
        Task task = new Task();
        copyRequestToTask(request,task);
        Task savedTask = taskRepository.save(task);
        return toResponseDto(savedTask);
    }

    public List<TaskResponseDto> getAllTask(Priority priority){
        List<Task> tasks;
        if(priority == null){
            tasks = taskRepository.findAll();
        }else {
            tasks = taskRepository.findByPriority(priority);
        }
        return tasks.stream()
                .map(this::toResponseDto)
                .toList();
    }

    public TaskResponseDto markTaskCompleted(Long id){
        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found with id: "+ id));
        task.setCompleted(true);
        return toResponseDto(taskRepository.save(task));
    }

    public void deletetask(Long id){
        if(!taskRepository.existsById(id)){
            throw new ResourceNotFoundException ("Task not found with id: "+ id);
        }
        taskRepository.deleteById(id);
    }

    public void copyRequestToTask(TaskRequestDto request,Task task){
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setPriority(request.priority());
    }

    public TaskResponseDto toResponseDto(Task task){
        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getPriority(),
                task.isCompleted(),
                task.getCreatedAt()
        );
    }
}
