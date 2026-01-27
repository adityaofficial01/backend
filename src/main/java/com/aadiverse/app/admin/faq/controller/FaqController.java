package com.aadiverse.app.admin.faq.controller;

import com.aadiverse.app.admin.faq.dto.CreateFaqRequest;
import com.aadiverse.app.admin.faq.dto.FaqListResponse;
import com.aadiverse.app.admin.faq.dto.FaqResponse;
import com.aadiverse.app.admin.faq.dto.UpdateFaqRequest;
import com.aadiverse.app.admin.faq.entity.Faq;
import com.aadiverse.app.admin.faq.service.FaqService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/faq")
public class FaqController {
    private final FaqService faqService;

    public FaqController(FaqService faqService) {
        this.faqService = faqService;
    }

    @PostMapping("/add")
    public ResponseEntity<FaqResponse> createFaq(@Valid @RequestBody CreateFaqRequest request){
        return ResponseEntity.ok(faqService.createFaq(request));
    }

    @PutMapping("/{id}")
    public FaqResponse updateFaq(
            @PathVariable Long id,
            @Valid @RequestBody UpdateFaqRequest request) {

        return faqService.updateFaq(id, request);
    }
    @GetMapping("/list")
    public ResponseEntity<Page<FaqListResponse>> listFaq(
            @RequestParam(required = false) String search,
            Pageable pageable
    ) {
        Page<FaqListResponse> response = faqService.listFaq(search, pageable);
        return ResponseEntity.ok(response);
    }




}
