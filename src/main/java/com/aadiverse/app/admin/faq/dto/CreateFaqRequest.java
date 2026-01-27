package com.aadiverse.app.admin.faq.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class CreateFaqRequest {
    @NotBlank(message = "question is required")
    private String question;
    @NotBlank(message = "answer is required")
    private String answer;
}
