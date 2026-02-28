package com.isaactreinos.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageDTO {
    private Long id;
    private Long senderId;
    private String senderName;
    private Long classId;
    private Long recipientId;
    private String content;
    private LocalDateTime sentAt;
    private LocalDateTime readAt;
}
