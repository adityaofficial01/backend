package com.aadiverse.app.admin.category.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCategoryRequest {
    @NotBlank(message = "name is required")
    private String name;

    private String description;

    private String imageUrl;
}
