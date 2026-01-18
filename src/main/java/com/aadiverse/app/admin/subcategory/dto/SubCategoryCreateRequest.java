package com.aadiverse.app.admin.subcategory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class SubCategoryCreateRequest {

    @NotBlank(message = "Subcategory name is required")
    private String name;

    private String description;

    @NotNull(message = "Category id is required")
    private Long categoryId;
}
