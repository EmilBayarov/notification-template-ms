package org.example.notificationtemplatems.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.notificationtemplatems.model.entity.Channels;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CreateTemplateRequest {
    private String code;
    private String name;
    private Channels channels;
    private List<String> variables;

}
