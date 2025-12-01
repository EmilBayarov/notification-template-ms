package org.example.notificationtemplatems.mapper;

import org.example.notificationtemplatems.model.dto.CreateTemplateRequest;
import org.example.notificationtemplatems.model.dto.TemplateResponse;
import org.example.notificationtemplatems.model.entity.NotificationTemplate;
import org.springframework.stereotype.Component;

@Component
public class TemplateMapper {

    public NotificationTemplate toEntity(CreateTemplateRequest request) {
        return NotificationTemplate.builder()
                .name(request.getName())
                .code(request.getCode())
                .channels(request.getChannels())
                .variables(request.getVariables())
                .build();
    }

    public TemplateResponse toResponse(NotificationTemplate template) {
        return TemplateResponse.builder()
                .id(template.getId())
                .name(template.getName())
                .code(template.getCode())
                .channels(template.getChannels())
                .variables(template.getVariables())
                .build();
    }
}
