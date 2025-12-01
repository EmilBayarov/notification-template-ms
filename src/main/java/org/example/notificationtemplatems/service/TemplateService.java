package org.example.notificationtemplatems.service;

import lombok.RequiredArgsConstructor;
import org.example.notificationtemplatems.mapper.TemplateMapper;
import org.example.notificationtemplatems.model.dto.CreateTemplateRequest;
import org.example.notificationtemplatems.model.dto.TemplateResponse;
import org.example.notificationtemplatems.model.entity.NotificationTemplate;
import org.example.notificationtemplatems.repository.TemplateRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TemplateService {
    private final TemplateRepository templateRepository;
    private final TemplateMapper templateMapper;

    public TemplateResponse create(CreateTemplateRequest request) throws RuntimeException {
        Optional<NotificationTemplate> templateOptional = templateRepository.findByCode(request.getCode());
        if (templateOptional.isPresent()) {
            throw new RuntimeException("Data already exist");
        }
        NotificationTemplate template = templateRepository.save(templateMapper.toEntity(request));
        return templateMapper.toResponse(template);
    }

    public TemplateResponse getById(String code) {
        NotificationTemplate template = templateRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Not found!"));
        return templateMapper.toResponse(template);
    }

}
