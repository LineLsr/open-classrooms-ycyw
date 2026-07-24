import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { ChatJoinComponent } from './chat/chat-join/chat-join.component';

const routes: Routes = [
  { path: '', component: ChatJoinComponent },
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
