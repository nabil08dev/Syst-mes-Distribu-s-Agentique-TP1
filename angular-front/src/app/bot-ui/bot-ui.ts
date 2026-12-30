import {Component, inject} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {HttpClient, HttpDownloadProgressEvent, HttpEventType, provideHttpClient} from '@angular/common/http';
import {observableToBeFn} from 'rxjs/internal/testing/TestScheduler';
import {map, Observable} from 'rxjs';
import {AsyncPipe} from '@angular/common';
import {MarkdownComponent} from 'ngx-markdown';
import {LoadingService} from '../services/loading';

@Component({
  imports: [
    FormsModule,
    AsyncPipe,
    MarkdownComponent
  ],
  selector: 'app-bot-ui',
  styleUrl: './bot-ui.css',
  templateUrl: './bot-ui.html',
})
export class BotUi {
  query:any;
  http = inject(HttpClient)
  response$! : Observable<any>
  public loadingService= inject(LoadingService);
  protected askAgent() {
    this.response$ =this.http.get("http://localhost:9090/EBANK-BOT/chat?query="+this.query,
      {responseType:'text'})
  }
  protected askAgentStream() {
    this.response$ =this.http.get("http://localhost:9090/EBANK-BOT/chatStream?query="+this.query,
      {responseType:'text', observe:"events" , reportProgress:true})
      .pipe(map(event=>{
        switch (event.type){
          case HttpEventType.Sent:
            return {'type':'sent'}
          case HttpEventType.DownloadProgress:
            return {type:"Response", content :(event as HttpDownloadProgressEvent).partialText}
          case HttpEventType.Response:
            return {type : "Response", content: event.body}
          default :
            return{type:"Other",data:event}
        }
      }))
  }
}
