import {Component, inject} from '@angular/core';
import {HttpClient, provideHttpClient} from '@angular/common/http';
import {AsyncPipe} from '@angular/common';
import {catchError, map, Observable, of} from 'rxjs';
import {observableToBeFn} from 'rxjs/internal/testing/TestScheduler';
import {AccountListState, RequestStatus,Account} from '../model/account.model';
import {LoadingService} from '../services/loading';

@Component({
  imports: [
    AsyncPipe
  ],
  selector: 'app-accounts',
  styleUrl: './accounts.css',
  templateUrl: './accounts.html',
})
export class Accounts {
  private  http=inject(HttpClient);
  public loadService=inject(LoadingService);
  accounts$: Observable<AccountListState> = this.http.get<Account[]>
  ("http://localhost:9090/EBANK-SERVICE/accounts")
  .pipe(
    map( resp =>{
  return{accounts:resp ,status:RequestStatus.SUCCESS}
  }),
    catchError((err,caught)=>{
      return of({status: RequestStatus.ERROR, errorMessage: err.statusText})
}))

  protected readonly RequestStatus = RequestStatus;
}
