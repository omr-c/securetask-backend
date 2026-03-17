package com.securetask.backend.dto;

import com.securetask.backend.enums.TaskStatus;
import lombok.Data;

@Data
public class TaskRequest {
    private String title;
    private String description;
    private TaskStatus status;
}