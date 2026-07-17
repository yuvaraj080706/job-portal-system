package com.jobportal.job_portal.entity;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class Skill {
    private Long id;
    private String name;
}
