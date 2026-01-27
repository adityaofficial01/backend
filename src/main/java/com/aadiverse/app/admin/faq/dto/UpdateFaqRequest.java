package com.aadiverse.app.admin.faq.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class UpdateFaqRequest {
    @NotBlank(message = "question s required")
    String question;
    @NotBlank(message = "answer is required")
    String answer;
}
