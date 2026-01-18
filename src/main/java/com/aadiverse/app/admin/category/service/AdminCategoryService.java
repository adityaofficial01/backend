package com.aadiverse.app.admin.category.service;

import com.aadiverse.app.admin.category.dto.CategoryListResponse;
import com.aadiverse.app.admin.category.dto.CategoryUpdateRequest;
import com.aadiverse.app.admin.category.dto.CreateCategoryRequest;
import com.aadiverse.app.admin.category.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminCategoryService {
    void createCategory(CreateCategoryRequest request);
    void deleteCategory(Long categoryId);
    void deactivateCategory(Long categoryId);
    void updateCategory(Long id, CategoryUpdateRequest request);
    Page<CategoryListResponse> listCategories(int status, String search, Pageable pageable);
}
