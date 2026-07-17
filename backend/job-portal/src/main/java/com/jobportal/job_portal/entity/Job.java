package com.jobportal.job_portal.entity;

import com.jobportal.job_portal.entity.enums.EmploymentType;
import com.jobportal.job_portal.entity.enums.ExperienceLevel;
import jakarta.persistence.Entity;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
public class Job {
    private Long id;
    private Employer employer;
    private String title;
    private String description;
    private String requirements;
    private String responsibilities;
    private String location;
    private EmploymentType employmentType;
    private ExperienceLevel experienceLevel;
    private Double salaryMin;
    private Double salaryMax;
    private LocalDate applicationDeadline;
    private boolean active;
    private LocalDateTime createdAt;
}
