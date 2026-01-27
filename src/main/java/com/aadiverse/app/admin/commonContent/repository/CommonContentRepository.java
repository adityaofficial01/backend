package com.aadiverse.app.admin.commonContent.repository;

import com.aadiverse.app.admin.commonContent.ContentType;
import com.aadiverse.app.admin.commonContent.entity.CommonContent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CommonContentRepository  extends JpaRepository<CommonContent,Long> {
    Optional<CommonContent> findByContentType(ContentType contentType);
}
