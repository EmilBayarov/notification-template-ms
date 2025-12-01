package org.example.notificationtemplatems.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.notificationtemplatems.model.entity.Channels;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TemplateResponse {
    private String id;
    private String code;
    private String name;
    private Channels channels;
    private List<String> variables;

}
