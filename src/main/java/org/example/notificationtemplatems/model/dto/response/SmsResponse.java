package org.example.notificationtemplatems.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SmsResponse extends GenerateTemplateResponse {
    private String body;
    private Integer maxLength;
}
