package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "roles")
public class RoleEntity {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String name;
    
    private String description;
    private Set<String> permissionIds;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
