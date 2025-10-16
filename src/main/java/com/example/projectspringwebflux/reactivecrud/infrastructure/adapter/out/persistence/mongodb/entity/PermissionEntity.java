package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "permissions")
public class PermissionEntity {
    @Id
    private String id;
    
    private String name;
    
    @Indexed(unique = true)
    private String code;
    
    private String description;
    private String resource;
    private String action;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
