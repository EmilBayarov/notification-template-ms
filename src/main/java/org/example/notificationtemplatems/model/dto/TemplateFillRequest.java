package org.example.notificationtemplatems.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.notificationtemplatems.model.entity.ChannelType;

import java.util.Map;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TemplateFillRequest {
    private String code;
    private ChannelType channelType;
    private Map<String, String> variables;
}
