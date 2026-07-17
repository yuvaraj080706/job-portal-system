package com.jobportal.job_portal.entity;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class Employer {
    private Long id;
    private User user;
    private String companyName;
    private String companyDescription;
    private String website;
    private String companyLogo;
    private String industry;
    private Integer companySize;
    private String location;
}
