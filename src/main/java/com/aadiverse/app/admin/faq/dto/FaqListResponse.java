package com.aadiverse.app.admin.faq.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class FaqListResponse {
    private Long id;
    private String question;
    private String answer;
}
