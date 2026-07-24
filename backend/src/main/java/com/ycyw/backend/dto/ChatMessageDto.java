package com.ycyw.backend.dto;

import com.ycyw.backend.model.TypeExpediteur;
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
public class ChatMessageDto {
    private Long id;
    private Long conversationId;
    private TypeExpediteur expediteur;
    private String contenu;
    private LocalDateTime dateEnvoi;
}
