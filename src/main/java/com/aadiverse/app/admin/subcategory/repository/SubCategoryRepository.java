package com.aadiverse.app.admin.subcategory.repository;

import com.aadiverse.app.admin.subcategory.entity.Subcategory;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubCategoryRepository extends JpaRepository<Subcategory, Long> {
    boolean existsByNameAndCategory_IdAndStatusNot(String name, Long categoryId, int status);
    boolean existsByNameIgnoreCaseAndCategory_IdAndIdNotAndStatusNot(
            String name,
            Long categoryId,
            @NotBlank(message = "subcategory id is required") String id,
            int status
    );

    Page<Subcategory> findByCategory_IdAndStatusNotAndNameContainingIgnoreCase(
            Long categoryId,
            int status,
            String name,
            Pageable pageable
    );

}
