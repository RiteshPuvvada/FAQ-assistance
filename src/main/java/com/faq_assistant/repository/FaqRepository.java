package com.faq_assistant.repository;

import com.faq_assistant.entity.Faq;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FaqRepository extends JpaRepository<Faq, Long>, JpaSpecificationExecutor<Faq> {

    @Query("""
            SELECT f FROM Faq f
            WHERE 
                (:search IS NULL OR LOWER(f.question) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(f.answer) LIKE LOWER(CONCAT('%', :search, '%')))
                AND (:categoryId IS NULL OR f.category.id = :categoryId)
            """)
    List<Faq> searchFaqs(
            @Param("search") String search,
            @Param("categoryId") Long categoryId
    );
}
