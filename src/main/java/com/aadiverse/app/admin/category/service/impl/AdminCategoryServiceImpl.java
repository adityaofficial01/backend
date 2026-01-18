package com.aadiverse.app.admin.category.service.impl;

import com.aadiverse.app.admin.category.dto.CategoryListResponse;
import com.aadiverse.app.admin.category.dto.CategoryUpdateRequest;
import com.aadiverse.app.admin.category.dto.CreateCategoryRequest;
import com.aadiverse.app.admin.category.entity.Category;
import com.aadiverse.app.admin.category.enums.CategoryStatus;
import com.aadiverse.app.admin.category.repository.CategoryRepository;
import com.aadiverse.app.admin.category.service.AdminCategoryService;
import com.aadiverse.app.exception.ResourceAlreadyExistsException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AdminCategoryServiceImpl implements AdminCategoryService {
    private final CategoryRepository categoryRepository;

    public AdminCategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void createCategory(CreateCategoryRequest request) {
        if(categoryRepository.existsByNameAndStatusNot(request.getName(), CategoryStatus.DELETED.getValue())){
            throw  new RuntimeException("Category already exists");
        }

        Category category = new Category();
        category.setName(request.getName());
        category.setStatus(CategoryStatus.ACTIVE.getValue());
        category.setDescription(request.getDescription());
        category.setImageUrl(request.getImageUrl());

        categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(()->new RuntimeException("category not found"));

        category.setStatus(CategoryStatus.DELETED.getValue());
        categoryRepository.save(category);
    }

    @Override
    public void deactivateCategory(Long categoryId) {
        Category category =  categoryRepository.findById(categoryId)
                .orElseThrow(()->new RuntimeException("category not found"));
        category.setStatus(CategoryStatus.DEACTIVATED.getValue());
        categoryRepository.save(category);
    }

    @Override
    public void updateCategory( Long id, CategoryUpdateRequest request) {
        Category category = categoryRepository.findById(id)
                        .orElseThrow(()->new RuntimeException("category not found"));

        //prevent updating deleted category
        if (category.getStatus() == CategoryStatus.DELETED.getValue()){
            throw  new IllegalStateException("Deleted category cannot be updated");
        }
        // check duplicate name exluding only this category
        boolean exists = categoryRepository.existsByNameAndStatusNot(request.getName(),CategoryStatus.DELETED.getValue());

        if (exists && !category.getName().equalsIgnoreCase(request.getName())) {
            throw new ResourceAlreadyExistsException("Category name already exists");
        }

        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setImageUrl(request.getImageUrl());
        categoryRepository.save(category);

    }

    @Override
    public Page<CategoryListResponse> listCategories(
            int status,
            String search,
            Pageable pageable
    ) {

        Page<Category> page = categoryRepository
                .findByStatusNotAndNameContainingIgnoreCase(
                        CategoryStatus.DELETED.getValue(),
                        search == null ? "" : search,
                        pageable
                );

        return page.map(category ->
                new CategoryListResponse(
                        category.getId(),
                        category.getName(),
                        category.getDescription(),
                        category.getImageUrl(),
                        category.getStatus()
                )
        );
    }




}
