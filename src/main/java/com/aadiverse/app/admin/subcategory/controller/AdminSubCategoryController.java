package com.aadiverse.app.admin.subcategory.controller;

import com.aadiverse.app.admin.subcategory.dto.SubCategoryCreateRequest;
import com.aadiverse.app.admin.subcategory.dto.SubCategoryUpdateRequest;
import com.aadiverse.app.admin.subcategory.service.AdminSubCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/subcategory")
public class AdminSubCategoryController {
    @Autowired
    private AdminSubCategoryService adminSubCategoryService;

    @PostMapping("/create")
    public ResponseEntity<?> createSubcategory(@Valid @RequestBody SubCategoryCreateRequest request){
        adminSubCategoryService.createSubCategory(request);
        return ResponseEntity.ok("Subcategory created successfully");
    }
    @PutMapping("/update")
    public ResponseEntity<?> updateSubCategory(@Valid @RequestBody SubCategoryUpdateRequest request){
        adminSubCategoryService.updateSubCategory(request);
        return ResponseEntity.ok("Subcategory updated successfully");
    }


}
