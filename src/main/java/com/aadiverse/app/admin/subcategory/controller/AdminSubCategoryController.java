package com.aadiverse.app.admin.subcategory.controller;

import com.aadiverse.app.admin.subcategory.dto.SubCategoryCreateRequest;
import com.aadiverse.app.admin.subcategory.dto.SubCategoryUpdateRequest;
import com.aadiverse.app.admin.subcategory.entity.Subcategory;
import com.aadiverse.app.admin.subcategory.service.AdminSubCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSubCategory(@PathVariable Long id){
        adminSubCategoryService.deleteSubcategory(id);
        return ResponseEntity.ok("Subcategory deleted successfully");
    }

    @GetMapping("/list")
    public ResponseEntity<?> listSubCategories(
            @RequestParam Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        return ResponseEntity.ok(
                adminSubCategoryService.listSubCategories(
                        categoryId,
                        search,
                        pageable
                )
        );
    }



}
