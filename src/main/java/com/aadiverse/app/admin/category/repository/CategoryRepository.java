package com.aadiverse.app.admin.category.repository;

import com.aadiverse.app.admin.category.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface  CategoryRepository extends JpaRepository<Category, Long> {
    //List only active categories(for users public later)
    List<Category> findByStatus(int status);

    boolean existsByNameAndStatusNot(String name, int Status);

    Page<Category> findByStatusNotAndNameContainingIgnoreCase(int status, String name, Pageable pageable);
}
