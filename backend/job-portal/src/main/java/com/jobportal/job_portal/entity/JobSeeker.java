package com.jobportal.job_portal.entity;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class JobSeeker {
    private Long id;
    private User user;
    private String headLine;
    private String summary;
    private Integer experience;
    private String currentLocation;
    private String expectedSalary;
    private String portfolioUrl;
    private String linkedinUrl;
    private String githubUrl;
    private String resumePath;
}
