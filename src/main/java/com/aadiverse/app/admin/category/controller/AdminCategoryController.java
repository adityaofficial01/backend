package com.aadiverse.app.admin.category.controller;

import com.aadiverse.app.admin.category.dto.CategoryListResponse;
import com.aadiverse.app.admin.category.dto.CategoryUpdateRequest;
import com.aadiverse.app.admin.category.dto.CreateCategoryRequest;
import com.aadiverse.app.admin.category.enums.CategoryStatus;
import com.aadiverse.app.admin.category.service.AdminCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/category")
public class AdminCategoryController {
    @Autowired
    private AdminCategoryService adminCategoryService;


    @GetMapping("/list")
    public ResponseEntity<Page<CategoryListResponse>> categoryList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search
    ) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdAt").descending()
        );

        Page<CategoryListResponse> response =
                adminCategoryService.listCategories(
                        CategoryStatus.ACTIVE.getValue(),
                        search,
                        pageable
                );

        return ResponseEntity.ok(response);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@Valid @RequestBody CreateCategoryRequest request) {
        adminCategoryService.createCategory(request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        adminCategoryService.deleteCategory(id);
        return new ResponseEntity<>("Category Deleted successfully", HttpStatus.OK);
    }

    @PatchMapping("/deactivate/{id}")
    public ResponseEntity<?> deactivateCategory(@PathVariable Long id) {
        adminCategoryService.deactivateCategory(id);
        return new ResponseEntity<>("Category deactivated successfully", HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Long id, @Valid @RequestBody CategoryUpdateRequest request){
        adminCategoryService.updateCategory(id, request);

        return new ResponseEntity<>("Category updated successfully", HttpStatus.OK);
    }
}
