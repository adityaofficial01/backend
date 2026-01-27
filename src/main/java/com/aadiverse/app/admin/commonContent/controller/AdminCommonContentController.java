package com.aadiverse.app.admin.commonContent.controller;


import com.aadiverse.app.admin.commonContent.ContentType;
import com.aadiverse.app.admin.commonContent.dto.CommonContentRequest;
import com.aadiverse.app.admin.commonContent.dto.CommonContentResponse;
import com.aadiverse.app.admin.commonContent.service.CommonContentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/common-content")
public class AdminCommonContentController {

    private final CommonContentService commonContentService;

    public AdminCommonContentController(CommonContentService commonContentService) {
        this.commonContentService = commonContentService;
    }

    // create or update
    @PostMapping
    public ResponseEntity<CommonContentResponse> saveOrUpdate( @RequestBody  CommonContentRequest commonContentRequest) {
        return ResponseEntity.ok(commonContentService.saveOrUpdate(commonContentRequest));
    }

    //get content by type
    @GetMapping("/{type}")
    public ResponseEntity<CommonContentResponse> getCommonContent(@PathVariable("type") ContentType type) {
        return  ResponseEntity.ok(commonContentService.getByType(type));
    }

    //activate deactivate
    @PatchMapping("/{type}/status")
    public ResponseEntity<String> updateStatus(@PathVariable("type") ContentType type,@RequestParam boolean isActive) {
        commonContentService.updateStatus(type,isActive);
        return ResponseEntity.ok("successfully updated status");

    }


}
