package com.aadiverse.app.admin.subcategory.service.serviceImpl;

import com.aadiverse.app.admin.category.entity.Category;
import com.aadiverse.app.admin.category.enums.CategoryStatus;
import com.aadiverse.app.admin.category.repository.CategoryRepository;
import com.aadiverse.app.admin.subcategory.dto.SubCategoryCreateRequest;
import com.aadiverse.app.admin.subcategory.dto.SubCategoryListResponse;
import com.aadiverse.app.admin.subcategory.dto.SubCategoryUpdateRequest;
import com.aadiverse.app.admin.subcategory.entity.Subcategory;
import com.aadiverse.app.admin.subcategory.enums.SubCategoryStatus;
import com.aadiverse.app.admin.subcategory.repository.SubCategoryRepository;
import com.aadiverse.app.admin.subcategory.service.AdminSubCategoryService;
import com.aadiverse.app.exception.ResourceAlreadyExistsException;
import com.aadiverse.app.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AdminSubCategoryServiceImpl implements AdminSubCategoryService {
    private final SubCategoryRepository subCategoryRepository;
    private final CategoryRepository categoryRepository;

    public AdminSubCategoryServiceImpl(SubCategoryRepository subCategoryRepository, CategoryRepository categoryRepository) {
        this.subCategoryRepository = subCategoryRepository;
        this.categoryRepository = categoryRepository;
    }


    @Override
    public void createSubCategory(SubCategoryCreateRequest request) {
        // validate if category exists or not
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        // prevent same category duplicay under a category
        boolean exists = subCategoryRepository.existsByNameAndCategory_IdAndStatusNot(request.getName(), request.getCategoryId(), SubCategoryStatus.DELETE.getValue());
        if (exists) {
            throw new ResourceAlreadyExistsException("Subcategory already exists");
        }

        Subcategory subcategory = new Subcategory();
        subcategory.setName(request.getName());
        subcategory.setCategory(category);
        subcategory.setDescription(request.getDescription());
        subcategory.setStatus(SubCategoryStatus.ACTIVE.getValue());
        subCategoryRepository.save(subcategory);


    }

    @Override
    public void updateSubCategory(SubCategoryUpdateRequest request) {

        Subcategory subcategory = subCategoryRepository.findById(Long.valueOf(request.getId()))
                .orElseThrow(() ->
                        new ResourceNotFoundException("Subcategory not found")
                );

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Category not found")
                );

        boolean exists = subCategoryRepository
                .existsByNameIgnoreCaseAndCategory_IdAndIdNotAndStatusNot(
                        request.getName(),
                        request.getCategoryId(),
                        request.getId(),
                        SubCategoryStatus.DELETE.getValue()
                );

        if (exists) {
            throw new ResourceAlreadyExistsException("Subcategory already exists");
        }

        subcategory.setName(request.getName());
        subcategory.setDescription(request.getDescription());
        subcategory.setCategory(category);

        subCategoryRepository.save(subcategory);
    }

    @Override
    public void deleteSubcategory(Long id) {
        Subcategory subcategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subcategory not found"));
        if (subcategory.getStatus() == SubCategoryStatus.DELETE.getValue()) {
            throw new IllegalStateException("Subcategory already exists");
        }

        subcategory.setStatus(SubCategoryStatus.DELETE.getValue());
        subCategoryRepository.save(subcategory);
    }

    @Override
    public Page<SubCategoryListResponse> listSubCategories(
            Long categoryId,
            String search,
            Pageable pageable
    ) {

        Page<Subcategory> page = subCategoryRepository
                .findByCategory_IdAndStatusNotAndNameContainingIgnoreCase(
                        categoryId,
                        CategoryStatus.DELETED.getValue(),
                        search == null ? "" : search,
                        pageable
                );

        return page.map(subCategory ->
                new SubCategoryListResponse(
                        subCategory.getId(),
                        subCategory.getName(),
                        subCategory.getDescription(),
                        subCategory.getStatus(),
                        subCategory.getCategory().getId(),
                        subCategory.getCategory().getName()
                )
        );
    }



}