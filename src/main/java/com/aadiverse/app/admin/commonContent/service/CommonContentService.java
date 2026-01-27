package com.aadiverse.app.admin.commonContent.service;

import com.aadiverse.app.admin.commonContent.ContentType;
import com.aadiverse.app.admin.commonContent.dto.CommonContentRequest;
import com.aadiverse.app.admin.commonContent.dto.CommonContentResponse;
import com.aadiverse.app.admin.commonContent.entity.CommonContent;

public interface CommonContentService {
    //save or update if exists or not
    public CommonContentResponse saveOrUpdate(CommonContentRequest request);
    // admin can view content even if inactive
    CommonContentResponse getByType(ContentType contentType);
    //Activate deactivate content
    void updateStatus(ContentType contentType, boolean isActive);

}
