package org.example.notificationtemplatems.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class EmailChannel {
    private String subject;
    private String body;
    private Boolean isHtml;
}
