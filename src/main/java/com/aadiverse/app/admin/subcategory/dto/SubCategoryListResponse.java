package com.aadiverse.app.admin.subcategory.dto;

import lombok.Getter;

@Getter
public class SubCategoryListResponse {

    private Long id;
    private String name;
    private String description;
    private int status;
    private Long categoryId;
    private String categoryName;

    public SubCategoryListResponse(
            Long id,
            String name,
            String description,
            int status,
            Long categoryId,
            String categoryName
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    // getters
}
