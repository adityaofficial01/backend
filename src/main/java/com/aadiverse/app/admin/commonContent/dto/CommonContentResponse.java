package com.aadiverse.app.admin.commonContent.dto;

import com.aadiverse.app.admin.commonContent.ContentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class CommonContentResponse {
    private Long id;
    private String title;
    private ContentType contentType;
    private String htmlContent;
    private Boolean isActive;
    private LocalDateTime updatedAt;
    private LocalDateTime createdAt;
}
