package com.aadiverse.app.admin.faq.service;

import com.aadiverse.app.admin.faq.dto.CreateFaqRequest;
import com.aadiverse.app.admin.faq.dto.FaqListResponse;
import com.aadiverse.app.admin.faq.dto.FaqResponse;
import com.aadiverse.app.admin.faq.dto.UpdateFaqRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FaqService {
    FaqResponse createFaq(CreateFaqRequest request);
    FaqResponse updateFaq(Long faqId, UpdateFaqRequest request);
    Page<FaqListResponse> listFaq( String search, Pageable pageable);

}
