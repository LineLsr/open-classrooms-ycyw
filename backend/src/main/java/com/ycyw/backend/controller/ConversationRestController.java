package com.ycyw.backend.controller;

import com.ycyw.backend.dto.ChatMessageDto;
import com.ycyw.backend.dto.ConversationDto;
import com.ycyw.backend.dto.CreateConversationRequest;
import com.ycyw.backend.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/conversations")
@RequiredArgsConstructor
public class ConversationRestController {

    private final ChatService chatService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConversationDto createConversation(@RequestBody CreateConversationRequest request) {
        return chatService.createConversation(request.getClientPseudo());
    }

    @GetMapping("/{id}/messages")
    public List<ChatMessageDto> getMessages(@PathVariable Long id) {
        return chatService.getMessages(id);
    }
}
