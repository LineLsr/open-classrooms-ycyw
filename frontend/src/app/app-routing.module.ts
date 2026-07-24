import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { ChatJoinComponent } from './chat/chat-join/chat-join.component';
import { ChatRoomComponent } from './chat/chat-room/chat-room.component';

const routes: Routes = [
  { path: '', component: ChatJoinComponent },
  { path: 'chat/:id', component: ChatRoomComponent },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
