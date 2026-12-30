import {Accounts} from '../accounts/accounts';

export interface Account{
  id?:number,
  balance?: number,
  createdAt?:string,
  type?: string,
  customerId?: number
}
export enum RequestStatus{
  SUCCESS, ERROR
}
export interface AccountListState{
  accounts? :Account[]
  status?: RequestStatus
  errorMessage?: string
}

