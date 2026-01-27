package com.aadiverse.app.admin.faq.repository;

import com.aadiverse.app.admin.faq.entity.Faq;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FaqRepository extends JpaRepository<Faq, Long> {
    boolean existsByQuestion(String question);
    boolean existsByQuestionAndIdNot(String question, Long id);
    Page<Faq> findByQuestionContainingIgnoreCase(String name, Pageable pageable);

}
