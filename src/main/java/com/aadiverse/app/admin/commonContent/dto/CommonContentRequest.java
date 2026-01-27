package com.aadiverse.app.admin.commonContent.dto;

import com.aadiverse.app.admin.commonContent.ContentType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommonContentRequest {
    private ContentType contentType;
    private String title;
    private String htmlContent;
    private Boolean isActive;
}
