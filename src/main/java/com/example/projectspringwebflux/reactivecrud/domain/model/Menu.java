package com.example.projectspringwebflux.reactivecrud.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Menu {
    private String id;
    private String name;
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
