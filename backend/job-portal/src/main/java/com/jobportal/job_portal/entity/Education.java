package com.jobportal.job_portal.entity;


import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class Education {
    private Long id;
    private JobSeeker jobSeeker;
    private String collegeName;
    private String degree;
    private String specialization;
    private Double cgpa;
    private Integer passingYear;
}
