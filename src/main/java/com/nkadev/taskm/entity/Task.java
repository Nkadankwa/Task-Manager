package com.nkadev.taskm.entity;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
public class Task {

    private Long id;
    private String taskTitle;
    private TaskStatus taskStatus;
    private String taskDescription;
    private java.time.Instant createdAt;
    private java.time.Instant updatedAt;
    private java.time.LocalDateTime endTime;
    private java.time.LocalDateTime beginTime;
    private String username;
    public enum TaskStatus {
        pending,
        in_progress,
        completed,
        cancelled
    }
}
