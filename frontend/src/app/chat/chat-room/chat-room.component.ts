import { Component, OnDestroy, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Subscription } from 'rxjs';

import { ChatService } from '../chat.service';
import { ChatMessage, TypeExpediteur } from '../models/chat-message.model';

@Component({
  selector: 'app-chat-room',
  templateUrl: './chat-room.component.html',
  styleUrls: ['./chat-room.component.scss']
})
export class ChatRoomComponent implements OnInit, OnDestroy {

  conversationId!: number;
  role!: TypeExpediteur;
  pseudo = '';
  messages: ChatMessage[] = [];
  draft = '';
  loading = true;
  errorMessage = '';

  private messagesSubscription?: Subscription;

  constructor(private route: ActivatedRoute, private chatService: ChatService) {}

  ngOnInit(): void {
    this.conversationId = Number(this.route.snapshot.paramMap.get('id'));
    this.role = (this.route.snapshot.queryParamMap.get('role') as TypeExpediteur) ?? 'CLIENT';
    this.pseudo = this.route.snapshot.queryParamMap.get('pseudo') ?? '';

    this.chatService.getMessages(this.conversationId).subscribe({
      next: (messages) => {
        this.messages = messages;
        this.loading = false;
      },
      error: () => {
        this.loading = false;
        this.errorMessage = "Impossible de charger l'historique des messages.";
      }
    });

    this.messagesSubscription = this.chatService.joinConversation(this.conversationId).subscribe(
      (message) => this.messages.push(message)
    );
  }

  ngOnDestroy(): void {
    this.messagesSubscription?.unsubscribe();
    this.chatService.disconnect();
  }

  send(): void {
    const contenu = this.draft.trim();
    if (!contenu) {
      return;
    }
    this.chatService.sendMessage(this.conversationId, this.role, contenu);
    this.draft = '';
  }
}
