package com.jobportal.job_portal.entity;

import jakarta.persistence.Entity;

import java.time.LocalDateTime;

@Entity
public class SavedJob {
    private Long id;
    private Job job;
    private JobSeeker jobSeeker;
    private LocalDateTime savedAt;
}
