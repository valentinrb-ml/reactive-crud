package com.example.projectspringwebflux.reactivecrud.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    private String id;
    private String name;
    private String description;
    private Set<String> permissionIds;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
