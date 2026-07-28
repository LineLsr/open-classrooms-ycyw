import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Client, IMessage } from '@stomp/stompjs';
import SockJS from 'sockjs-client';
import { Observable, Subject } from 'rxjs';

import { ChatMessage, Conversation, TypeExpediteur } from './models/chat-message.model';

const API_BASE_URL = 'http://localhost:8080';

@Injectable({
  providedIn: 'root'
})
export class ChatService {

  private client: Client | null = null;

  constructor(private http: HttpClient) {}

  createConversation(clientPseudo: string): Observable<Conversation> {
    return this.http.post<Conversation>(`${API_BASE_URL}/api/conversations`, { clientPseudo });
  }

  getMessages(conversationId: number): Observable<ChatMessage[]> {
    return this.http.get<ChatMessage[]>(`${API_BASE_URL}/api/conversations/${conversationId}/messages`);
  }

  joinConversation(conversationId: number): Observable<ChatMessage> {
    const messages$ = new Subject<ChatMessage>();

    this.client = new Client({
      webSocketFactory: () => new SockJS(`${API_BASE_URL}/ws`),
      reconnectDelay: 5000,
      onConnect: () => {
        this.client?.subscribe(`/topic/conversation/${conversationId}`, (frame: IMessage) => {
          messages$.next(JSON.parse(frame.body) as ChatMessage);
        });
      }
    });

    this.client.activate();

    return messages$.asObservable();
  }

  sendMessage(conversationId: number, expediteur: TypeExpediteur, contenu: string): void {
    this.client?.publish({
      destination: `/app/chat/${conversationId}/send`,
      body: JSON.stringify({ expediteur, contenu })
    });
  }

  disconnect(): void {
    this.client?.deactivate();
    this.client = null;
  }
}
