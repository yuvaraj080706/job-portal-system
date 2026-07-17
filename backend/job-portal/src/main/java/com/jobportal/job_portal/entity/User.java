package com.jobportal.job_portal.entity;


import com.jobportal.job_portal.entity.enums.Role;
import jakarta.persistence.Entity;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class User {
    private Long id;
    private String firstName;
    private String LastName;
    private String email;
    private String password;
    private String phone;
    private Role role;
    private boolean active;
    private LocalDateTime createdAt;
}
