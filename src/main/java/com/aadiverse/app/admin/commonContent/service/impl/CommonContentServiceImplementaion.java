package com.aadiverse.app.admin.commonContent.service.impl;

import com.aadiverse.app.admin.commonContent.ContentType;
import com.aadiverse.app.admin.commonContent.dto.CommonContentRequest;
import com.aadiverse.app.admin.commonContent.dto.CommonContentResponse;
import com.aadiverse.app.admin.commonContent.entity.CommonContent;
import com.aadiverse.app.admin.commonContent.repository.CommonContentRepository;
import com.aadiverse.app.admin.commonContent.service.CommonContentService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CommonContentServiceImplementaion implements CommonContentService {
    private final CommonContentRepository commonContentRepository;

    public CommonContentServiceImplementaion(CommonContentRepository commonContentRepository) {
        this.commonContentRepository = commonContentRepository;
    }

    @Override
    public CommonContentResponse saveOrUpdate(CommonContentRequest request) {
        CommonContent content = commonContentRepository.findByContentType(request.getContentType())
                .orElseGet(CommonContent::new);


        content.setContentType(request.getContentType());
        content.setTitle(request.getTitle());
        content.setHtmlContent(request.getHtmlContent());
        CommonContent savedCommonContent = commonContentRepository.save(content);

        return mapToResponse(savedCommonContent);
    }

    @Override
    @Transactional
    public CommonContentResponse getByType(ContentType contentType) {
        CommonContent content = commonContentRepository
                .findByContentType(contentType)
                .orElseThrow(() -> new RuntimeException("Content not found"));
        return mapToResponse(content);


    }


    @Override
    public void updateStatus(ContentType contentType, boolean isActive) {

        CommonContent content = commonContentRepository
                .findByContentType(contentType)
                .orElseThrow(() -> new RuntimeException("Content not found"));

        content.setIsActive(isActive);
        commonContentRepository.save(content);
    }

    private CommonContentResponse mapToResponse(CommonContent content) {
        return CommonContentResponse.builder()
                .id(content.getId())
                .contentType(content.getContentType())
                .title(content.getTitle())
                .htmlContent(content.getHtmlContent())
                .isActive(content.getIsActive())
                .createdAt(content.getCreatedAt())
                .updatedAt(content.getUpdatedAt())
                .build();
    }
}


