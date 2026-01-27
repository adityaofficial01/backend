package com.aadiverse.app.admin.faq.service.Impl;

import com.aadiverse.app.admin.faq.dto.CreateFaqRequest;
import com.aadiverse.app.admin.faq.dto.FaqListResponse;
import com.aadiverse.app.admin.faq.dto.FaqResponse;
import com.aadiverse.app.admin.faq.dto.UpdateFaqRequest;
import com.aadiverse.app.admin.faq.entity.Faq;
import com.aadiverse.app.admin.faq.repository.FaqRepository;
import com.aadiverse.app.admin.faq.service.FaqService;
import com.aadiverse.app.exception.ResourceAlreadyExistsException;
import com.aadiverse.app.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class FaqServiceImpl implements FaqService {
    @Autowired
    private FaqRepository faqRepository;

    @Override
    public FaqResponse createFaq(CreateFaqRequest request) {
        boolean isExist = faqRepository.existsByQuestion(request.getQuestion());
        if (isExist) {
            throw new ResourceAlreadyExistsException("Faq already exist");
        }
        Faq faq = Faq.builder()
                .question(request.getQuestion())
                .answer(request.getAnswer())
                .build();
        faqRepository.save(faq);

        return FaqResponse.builder()
                .id(faq.getId())
                .question(faq.getQuestion())
                .answer(faq.getAnswer())
                .build();
    }

    @Override
    public FaqResponse updateFaq(Long faqId, UpdateFaqRequest request) {
        Faq faq = faqRepository.findById(faqId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("FAQ not found with id: " + faqId)
                );
        if (faqRepository.existsByQuestionAndIdNot(request.getQuestion(), faq.getId())) {
            throw new ResourceAlreadyExistsException("Faq already exist");
        }
        faq.setQuestion(request.getQuestion());
        faq.setAnswer(request.getAnswer());
        faqRepository.save(faq);

        return FaqResponse.builder()
                .id(faq.getId())
                .question(faq.getQuestion())
                .answer(faq.getAnswer())
                .build();

    }

    @Override
    public Page<FaqListResponse> listFaq(String search, Pageable pageable) {
        Page<Faq> page = faqRepository.findByQuestionContainingIgnoreCase(
                search == null ? "" : search,
                pageable
        );

        return page.map(faq -> FaqListResponse.builder()
                .id(faq.getId())
                .question(faq.getQuestion())
                .answer(faq.getAnswer())
                .build()
        );
    }


}
