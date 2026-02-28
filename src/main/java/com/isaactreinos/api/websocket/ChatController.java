package com.isaactreinos.api.websocket;

import com.isaactreinos.api.dto.MessageDTO;
import com.isaactreinos.api.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final MessageService messageService;

    /**
     * Envia mensagem para um chat de turma
     * Endpoint: /app/class/{classId}
     * Broadcast para: /topic/class/{classId}
     */
    @MessageMapping("/class/{classId}")
    @SendTo("/topic/class/{classId}")
    public MessageDTO sendClassMessage(
            @Payload ChatMessage message,
            @DestinationVariable Long classId) {
        
        var savedMessage = messageService.sendClassMessage(
                classId,
                message.getSenderId(),
                message.getContent()
        );
        
        return messageService.convertToDTO(savedMessage);
    }

    /**
     * Envia mensagem privada para o admin/outro usuário
     * Endpoint: /app/private/{recipientId}
     * Broadcast para: /queue/private/{recipientId}
     */
    @MessageMapping("/private/{recipientId}")
    @SendTo("/queue/private/{recipientId}")
    public MessageDTO sendPrivateMessage(
            @Payload ChatMessage message,
            @DestinationVariable Long recipientId) {
        
        var savedMessage = messageService.sendPrivateMessage(
                message.getSenderId(),
                recipientId,
                message.getContent()
        );
        
        return messageService.convertToDTO(savedMessage);
    }

}
