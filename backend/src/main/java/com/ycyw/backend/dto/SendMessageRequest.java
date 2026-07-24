package com.ycyw.backend.dto;

import com.ycyw.backend.model.TypeExpediteur;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SendMessageRequest {
    private TypeExpediteur expediteur;
    private String contenu;
}
