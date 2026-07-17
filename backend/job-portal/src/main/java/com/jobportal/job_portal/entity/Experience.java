package com.jobportal.job_portal.entity;

import jakarta.persistence.Entity;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Experience {
    private Long id;
    private JobSeeker jobSeeker;
    private String company;
    private String designation;
    private LocalDate startDate;
    private LocalDate endDate;
    private String description;
}
