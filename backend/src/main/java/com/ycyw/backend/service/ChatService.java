package com.ycyw.backend.service;

import com.ycyw.backend.dto.ChatMessageDto;
import com.ycyw.backend.dto.ConversationDto;
import com.ycyw.backend.model.ConversationSupport;
import com.ycyw.backend.model.MessageSupport;
import com.ycyw.backend.model.StatutConversation;
import com.ycyw.backend.model.TypeExpediteur;
import com.ycyw.backend.repository.ConversationSupportRepository;
import com.ycyw.backend.repository.MessageSupportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ConversationSupportRepository conversationRepository;
    private final MessageSupportRepository messageRepository;

    public ConversationDto createConversation(String clientPseudo) {
        ConversationSupport conversation = ConversationSupport.builder()
                .clientPseudo(clientPseudo)
                .statut(StatutConversation.OUVERTE)
                .dateCreation(LocalDateTime.now())
                .build();
        ConversationSupport saved = conversationRepository.save(conversation);
        return toConversationDto(saved);
    }

    public List<ChatMessageDto> getMessages(Long conversationId) {
        return messageRepository.findByConversationIdOrderByDateEnvoiAsc(conversationId).stream()
                .map(this::toMessageDto)
                .toList();
    }

    public ChatMessageDto sendMessage(Long conversationId, TypeExpediteur expediteur, String contenu) {
        ConversationSupport conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new IllegalArgumentException("Conversation introuvable : " + conversationId));

        MessageSupport message = MessageSupport.builder()
                .conversation(conversation)
                .expediteur(expediteur)
                .contenu(contenu)
                .dateEnvoi(LocalDateTime.now())
                .build();

        MessageSupport saved = messageRepository.save(message);
        return toMessageDto(saved);
    }

    private ConversationDto toConversationDto(ConversationSupport conversation) {
        return ConversationDto.builder()
                .id(conversation.getId())
                .clientPseudo(conversation.getClientPseudo())
                .statut(conversation.getStatut())
                .dateCreation(conversation.getDateCreation())
                .build();
    }

    private ChatMessageDto toMessageDto(MessageSupport message) {
        return ChatMessageDto.builder()
                .id(message.getId())
                .conversationId(message.getConversation().getId())
                .expediteur(message.getExpediteur())
                .contenu(message.getContenu())
                .dateEnvoi(message.getDateEnvoi())
                .build();
    }
}
