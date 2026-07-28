export type TypeExpediteur = 'CLIENT' | 'CONSEILLER';

export interface ChatMessage {
  id?: number;
  conversationId: number;
  expediteur: TypeExpediteur;
  contenu: string;
  dateEnvoi?: string;
}

export interface Conversation {
  id: number;
  clientPseudo: string;
  statut: 'OUVERTE' | 'FERMEE';
  dateCreation: string;
}
