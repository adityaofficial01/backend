package com.aadiverse.app.admin.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class CategoryUpdateRequest {
    @NotBlank(message = "name is required")
    private String name;

    private String description;

    @NotBlank(message = "please provide category id")

    private String imageUrl;
}
