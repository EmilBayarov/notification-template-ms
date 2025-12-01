package org.example.notificationtemplatems.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document
public class NotificationTemplate {
    @Id
    private String id;
    private String code;
    private String name;

    private Channels channels;
    private List<String> variables;
    private Boolean enabled;

    private LocalDateTime createdAt;
    private LocalDateTime updateAt;

}
