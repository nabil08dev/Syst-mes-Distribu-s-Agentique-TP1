import {Injectable, Service, signal} from '@angular/core';


@Injectable({
  providedIn:'root',
})
export class LoadingService {
  loading= signal<boolean>(false);

  public isLoading = this.loading.asReadonly();

  public  setLoading(valvue:boolean){
    this.loading.set(valvue);
  }
}
