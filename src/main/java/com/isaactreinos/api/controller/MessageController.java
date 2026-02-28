package com.isaactreinos.api.controller;

import com.isaactreinos.api.dto.MessageDTO;
import com.isaactreinos.api.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class MessageController {

    private final MessageService messageService;

    @GetMapping("/class/{classId}")
    public ResponseEntity<List<MessageDTO>> getClassMessages(@PathVariable Long classId) {
        List<MessageDTO> messages = messageService.getClassMessages(classId)
                .stream()
                .map(messageService::convertToDTO)
                .toList();
        return ResponseEntity.ok(messages);
    }

    @GetMapping("/private/{userId}")
    public ResponseEntity<List<MessageDTO>> getPrivateMessages(
            @PathVariable Long userId,
            @RequestParam Long otherUserId) {
        List<MessageDTO> messages = messageService.getPrivateMessages(userId, otherUserId)
                .stream()
                .map(messageService::convertToDTO)
                .toList();
        return ResponseEntity.ok(messages);
    }

    @GetMapping("/unread")
    public ResponseEntity<List<MessageDTO>> getUnreadMessages(@RequestParam Long userId) {
        List<MessageDTO> messages = messageService.getUnreadPrivateMessages(userId)
                .stream()
                .map(messageService::convertToDTO)
                .toList();
        return ResponseEntity.ok(messages);
    }

    @PutMapping("/{id}/mark-read")
    public ResponseEntity<MessageDTO> markAsRead(@PathVariable Long id) {
        var message = messageService.markAsRead(id);
        return ResponseEntity.ok(messageService.convertToDTO(message));
    }

}
