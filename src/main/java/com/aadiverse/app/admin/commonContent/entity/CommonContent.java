package com.aadiverse.app.admin.commonContent.entity;

import com.aadiverse.app.admin.commonContent.ContentType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "common_content")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommonContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // PRIVACY_POLICY, TERMS_OF_SERVICE, ABOUT_US, etc.
    @Enumerated(EnumType.STRING)
    @Column(name = "content_type", nullable = false, unique = true)
    private ContentType contentType;

    // Title shown in admin panel / app
    @Column(nullable = false)
    private String title;

    // HTML / rich text content
    @Lob
    @Column(name = "html_content", nullable = false)
    private String htmlContent;

    // true = active, false = inactive
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
