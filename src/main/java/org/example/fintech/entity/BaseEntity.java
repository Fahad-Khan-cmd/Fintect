package org.example.fintech.entity;


import jakarta.persistence.Entity;

import java.time.LocalDateTime;


public class BaseEntity {

    private LocalDateTime createdAt;
    private String createdBy;
    private LocalDateTime updatedAt;
    private String updatedBy;

}
