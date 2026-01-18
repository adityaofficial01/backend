package com.aadiverse.app.admin.subcategory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubCategoryUpdateRequest {
    @NotBlank(message = "subcategory name is required")
    private String name;
    @NotBlank(message = "subcategory id is required")
    private String id;
    private String description;
    @NotNull(message = "Category id is required")
    private Long categoryId;
}
