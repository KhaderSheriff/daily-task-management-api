package com.example.Daily_Task_Management.dto;

import com.example.Daily_Task_Management.enums.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TaskRequestDto(

        @NotBlank(message = "Title cannot be blank")
        @Size(min = 3, message = "Title must contain at least 3 characters")
        String title,

        String description,

        @NotNull(message = "Priority is required")
        Priority priority

) {}
