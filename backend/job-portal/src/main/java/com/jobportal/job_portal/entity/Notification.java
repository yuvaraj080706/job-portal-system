package com.jobportal.job_portal.entity;

import jakarta.persistence.Entity;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Notification {
    private Long id;
    private User user;
    private String title;
    private String message;
    private boolean read;
    private LocalDateTime createdAt;
}
