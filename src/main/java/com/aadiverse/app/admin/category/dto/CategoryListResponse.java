package com.aadiverse.app.admin.category.dto;

import lombok.Getter;

@Getter
public class CategoryListResponse {
    private Long id;
    private String name;
    private String description;
    private String imageUrl;
    private int status;

    public CategoryListResponse(Long id, String name, String description, String imageUrl, int status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.status = status;
    }
}
