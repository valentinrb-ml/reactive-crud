package com.example.projectspringwebflux.reactivecrud.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Permission {
    private String id;
    private String name;
    private String code;
    private String description;
    private String resource;
    private String action;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
