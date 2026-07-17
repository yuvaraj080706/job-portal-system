package com.jobportal.job_portal.entity;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class JobSeekerSkill {
    private Long id;
    private JobSeeker jobSeeker;
    private Skill skill;
    private Integer proficiency;
}
