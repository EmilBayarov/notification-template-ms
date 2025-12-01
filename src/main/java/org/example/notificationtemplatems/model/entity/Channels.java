package org.example.notificationtemplatems.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Channels {
    private SmsChannel smsChannel;
    private EmailChannel emailChannel;

}
