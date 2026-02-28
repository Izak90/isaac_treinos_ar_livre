package com.isaactreinos.api.service;

import com.isaactreinos.api.dto.MessageDTO;
import com.isaactreinos.api.model.Message;
import com.isaactreinos.api.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserService userService;

    public Message sendClassMessage(Long classId, Long senderId, String content) {
        var sender = userService.getUserById(senderId);
        var classEntity = new com.isaactreinos.api.model.Class();
        classEntity.setId(classId);

        Message message = Message.builder()
                .sender(sender)
                .classEntity(classEntity)
                .content(content)
                .build();

        return messageRepository.save(message);
    }

    public Message sendPrivateMessage(Long senderId, Long recipientId, String content) {
        var sender = userService.getUserById(senderId);
        var recipient = userService.getUserById(recipientId);

        Message message = Message.builder()
                .sender(sender)
                .recipient(recipient)
                .content(content)
                .build();

        return messageRepository.save(message);
    }

    public List<Message> getClassMessages(Long classId) {
        return messageRepository.findByClassEntityIdOrderBySentAtDesc(classId);
    }

    public List<Message> getPrivateMessages(Long userId1, Long userId2) {
        return messageRepository.findBySenderIdAndRecipientIdOrRecipientIdAndSenderIdOrderBySentAtDesc(
                userId1, userId2, userId2, userId1);
    }

    public List<Message> getUnreadPrivateMessages(Long userId) {
        return messageRepository.findUnreadPrivateMessages(userId);
    }

    public Message markAsRead(Long messageId) {
        Message message = messageRepository.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        message.setReadAt(LocalDateTime.now());
        return messageRepository.save(message);
    }

    public MessageDTO convertToDTO(Message message) {
        return MessageDTO.builder()
                .id(message.getId())
                .senderId(message.getSender().getId())
                .senderName(message.getSender().getFullName())
                .classId(message.getClassEntity() != null ? message.getClassEntity().getId() : null)
                .recipientId(message.getRecipient() != null ? message.getRecipient().getId() : null)
                .content(message.getContent())
                .sentAt(message.getSentAt())
                .readAt(message.getReadAt())
                .build();
    }

}
