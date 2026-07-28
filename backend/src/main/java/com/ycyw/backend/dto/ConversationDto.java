package com.ycyw.backend.dto;

import com.ycyw.backend.model.StatutConversation;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConversationDto {
    private Long id;
    private String clientPseudo;
    private StatutConversation statut;
    private LocalDateTime dateCreation;
}
