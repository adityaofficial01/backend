package com.aadiverse.app.admin.subcategory.service;

import com.aadiverse.app.admin.subcategory.dto.SubCategoryCreateRequest;
import com.aadiverse.app.admin.subcategory.dto.SubCategoryListResponse;
import com.aadiverse.app.admin.subcategory.dto.SubCategoryUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AdminSubCategoryService {
    void createSubCategory(SubCategoryCreateRequest request);
    void updateSubCategory(SubCategoryUpdateRequest request);
    void deleteSubcategory(Long id);
    Page<SubCategoryListResponse> listSubCategories(
            Long categoryId,
            String search,
            Pageable pageable
    );

}
