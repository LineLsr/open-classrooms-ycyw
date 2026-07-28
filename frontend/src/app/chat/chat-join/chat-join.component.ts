import { Component } from '@angular/core';
import { Router } from '@angular/router';

import { ChatService } from '../chat.service';
import { TypeExpediteur } from '../models/chat-message.model';

interface RoleOption {
  label: string;
  value: TypeExpediteur;
}

@Component({
  selector: 'app-chat-join',
  templateUrl: './chat-join.component.html',
  styleUrls: ['./chat-join.component.scss']
})
export class ChatJoinComponent {

  roles: RoleOption[] = [
    { label: 'Client', value: 'CLIENT' },
    { label: 'Conseiller', value: 'CONSEILLER' }
  ];

  pseudo = '';
  role: TypeExpediteur | null = null;
  conversationId: number | null = null;
  loading = false;
  errorMessage = '';

  constructor(private chatService: ChatService, private router: Router) {}

  get isConseiller(): boolean {
    return this.role === 'CONSEILLER';
  }

  get canSubmit(): boolean {
    if (!this.pseudo || !this.role) {
      return false;
    }
    return this.isConseiller ? !!this.conversationId : true;
  }

  submit(): void {
    if (!this.canSubmit) {
      return;
    }

    this.errorMessage = '';

    if (this.isConseiller) {
      this.goToConversation(this.conversationId as number);
      return;
    }

    this.loading = true;
    this.chatService.createConversation(this.pseudo).subscribe({
      next: (conversation) => this.goToConversation(conversation.id),
      error: () => {
        this.loading = false;
        this.errorMessage = 'Impossible de créer la conversation. Le serveur est-il démarré ?';
      }
    });
  }

  private goToConversation(conversationId: number): void {
    this.router.navigate(['/chat', conversationId], {
      queryParams: { role: this.role, pseudo: this.pseudo }
    });
  }
}
