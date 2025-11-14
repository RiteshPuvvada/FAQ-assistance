package com.faq_assistant.service;

import com.faq_assistant.dto.CreateFaqRequest;
import com.faq_assistant.dto.UpdateFaqRequest;
import com.faq_assistant.entity.*;
import com.faq_assistant.entity.Category;
import com.faq_assistant.entity.Faq;
import com.faq_assistant.entity.User;
import com.faq_assistant.repository.FaqRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FaqService {

    private final FaqRepository faqRepository;
    private final CategoryService categoryService;
    private final UserService userService;
    private final TagService tagService;

    // ---------------- CREATE ----------------
    public Faq createFaq(CreateFaqRequest request) {

        Category category = categoryService.getById(request.getCategoryId());
        User creator = userService.getById(request.getCreatedBy());
        User updater = userService.getById(request.getUpdatedBy());
        var tags = tagService.getTagsByIds(request.getTagIds());

        Faq faq = Faq.builder()
                .question(request.getQuestion())
                .answer(request.getAnswer())
                .category(category)
                .createdBy(creator)
                .updatedBy(updater)
                .tags(tags)
                .build();

        return faqRepository.save(faq);
    }

    // ---------------- UPDATE ----------------
    public Faq updateFaq(Long id, UpdateFaqRequest request) {
        Faq faq = getById(id);

        faq.setQuestion(request.getQuestion());
        faq.setAnswer(request.getAnswer());

        if (request.getCategoryId() != null) {
            faq.setCategory(categoryService.getById(request.getCategoryId()));
        }

        if (request.getUpdatedBy() != null) {
            faq.setUpdatedBy(userService.getById(request.getUpdatedBy()));
        }

        if (request.getTagIds() != null) {
            faq.setTags(tagService.getTagsByIds(request.getTagIds()));
        }

        return faqRepository.save(faq);
    }

    // ---------------- GET ----------------
    public Faq getById(Long id) {
        return faqRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FAQ not found: " + id));
    }

    // ---------------- DELETE ----------------
    public void deleteFaq(Long id) {
        faqRepository.deleteById(id);
    }

    // ---------------- SEARCH + FILTER ----------------
    public Page<Faq> searchFaqs(String search, Long categoryId, List<Long> tagIds, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Specification<Faq> spec = Specification.where(null);

        if (search != null && !search.isEmpty()) {
            spec = spec.and((root, query, cb) ->
                    cb.or(
                            cb.like(cb.lower(root.get("question")), "%" + search.toLowerCase() + "%"),
                            cb.like(cb.lower(root.get("answer")), "%" + search.toLowerCase() + "%")
                    )
            );
        }

        if (categoryId != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("category").get("id"), categoryId)
            );
        }

        if (tagIds != null && !tagIds.isEmpty()) {
            spec = spec.and((root, query, cb) -> root.join("tags").get("id").in(tagIds));
        }

        return faqRepository.findAll(spec, pageable);
    }
}
