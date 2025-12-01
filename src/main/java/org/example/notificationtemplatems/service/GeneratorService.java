package org.example.notificationtemplatems.service;

import lombok.RequiredArgsConstructor;
import org.example.notificationtemplatems.model.dto.response.EmailResponse;
import org.example.notificationtemplatems.model.dto.response.GenerateTemplateResponse;
import org.example.notificationtemplatems.model.dto.TemplateFillRequest;
import org.example.notificationtemplatems.model.dto.response.SmsResponse;
import org.example.notificationtemplatems.model.entity.ChannelType;
import org.example.notificationtemplatems.model.entity.EmailChannel;
import org.example.notificationtemplatems.model.entity.NotificationTemplate;
import org.example.notificationtemplatems.model.entity.SmsChannel;
import org.example.notificationtemplatems.repository.TemplateRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class GeneratorService {
    private final TemplateRepository templateRepository;

    public GenerateTemplateResponse fillTemplate(TemplateFillRequest request) {
        NotificationTemplate template = templateRepository.findByCode(request.getCode())
                .orElseThrow(() -> new RuntimeException("Template not found!"));

        return buildTemplate(template, request);

    }

    public GenerateTemplateResponse buildTemplate(NotificationTemplate template,
                                                  TemplateFillRequest request) {
        for (String v : template.getVariables()) {
            if (!request.getVariables().containsKey(v)) {
                throw new RuntimeException("Missing variable: " + v);
            }
        }

        if (request.getChannelType() == ChannelType.SMS) {
            return buildSmsTemplate(template, request);
        } else if (request.getChannelType() == ChannelType.EMAIL) {
            return buildEmailTemplate(template, request);
        }

        throw new RuntimeException("Unsupported channel: " + request.getChannelType());
    }

    private GenerateTemplateResponse buildSmsTemplate(NotificationTemplate template,
                                                      TemplateFillRequest request) {
        String smsBody = template.getChannels().getSmsChannel().getBody();
        for (Map.Entry<String, String> entry : request.getVariables().entrySet()) {
            smsBody = smsBody.replace("{{" + entry.getKey() + "}}", entry.getValue());
        }
        SmsChannel sms = template.getChannels().getSmsChannel();
        return SmsResponse.builder()
                .body(smsBody)
                .maxLength(sms.getMaxLength())
                .build();
    }

    private GenerateTemplateResponse buildEmailTemplate(NotificationTemplate template,
                                                        TemplateFillRequest request) {
        EmailChannel email = template.getChannels().getEmailChannel();
        String subject = email.getSubject();
        String body = email.getBody();
        for (Map.Entry<String, String> entry : request.getVariables().entrySet()) {
            subject = subject.replace("{{" + entry.getKey() + "}}", entry.getValue());
            body = body.replace("{{" + entry.getKey() + "}}", entry.getValue());
        }
        return EmailResponse.builder()
                .subject(subject)
                .body(body)
                .isHtml(email.getIsHtml())
                .build();
    }




}