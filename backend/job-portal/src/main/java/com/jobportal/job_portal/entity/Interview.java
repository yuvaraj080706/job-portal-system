package com.jobportal.job_portal.entity;

import jakarta.persistence.Entity;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Interview {
    private Long id;
    private Application application;
    private LocalDateTime interviewDate;
    private String mode;
    private String meetingLink;
    private String notes;
}
