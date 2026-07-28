package com.ycyw.backend.controller;

import com.ycyw.backend.dto.ChatMessageDto;
import com.ycyw.backend.dto.SendMessageRequest;
import com.ycyw.backend.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat/{conversationId}/send")
    public void sendMessage(@DestinationVariable Long conversationId, @Payload SendMessageRequest request) {
        ChatMessageDto message = chatService.sendMessage(conversationId, request.getExpediteur(), request.getContenu());
        messagingTemplate.convertAndSend("/topic/conversation/" + conversationId, message);
    }
}
