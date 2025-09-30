package com.example.demo.dto.event;

import com.example.demo.model.enums.EmailType;
import lombok.Builder;

@Builder
public record EmailEvent(
        String to,
        String subject,
        String content,
        EmailType emailType
) {
}
