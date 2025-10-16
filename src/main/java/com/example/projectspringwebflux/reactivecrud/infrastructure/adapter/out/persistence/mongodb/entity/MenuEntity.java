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
@Document(collection = "menus")
public class MenuEntity {
    @Id
    private String id;
    
    @Indexed
    private String name;
    
    @Indexed
    private String path;
    
    private String icon;
    private Integer order;
    private String parentId;
    private Set<String> permissionIds;
    private boolean visible;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
