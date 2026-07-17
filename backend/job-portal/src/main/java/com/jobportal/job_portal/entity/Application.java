package com.jobportal.job_portal.entity;

import com.jobportal.job_portal.entity.enums.ApplicationStatus;
import jakarta.persistence.Entity;
import lombok.Data;

import java.time.LocalTime;

@Data
@Entity
public class Application {
    private Long id;
    private Job job;
    private JobSeeker jobSeeker;
    private String coverLetter;
    private String resumePath;
    private ApplicationStatus status;
    private LocalTime appliedAt;
}
