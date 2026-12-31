package com.example.Daily_Task_Management.repostiory;

import com.example.Daily_Task_Management.entity.Task;
import com.example.Daily_Task_Management.enums.Priority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByPriority(Priority priority);
}
