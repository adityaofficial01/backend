package com.aadiverse.app.admin.subcategory.service;

import com.aadiverse.app.admin.subcategory.dto.SubCategoryCreateRequest;
import com.aadiverse.app.admin.subcategory.dto.SubCategoryUpdateRequest;
import com.aadiverse.app.exception.ResourceNotFoundException;

public interface AdminSubCategoryService {
    void createSubCategory(SubCategoryCreateRequest request);
    void updateSubCategory(SubCategoryUpdateRequest request);
}
