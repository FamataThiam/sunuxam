import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Epreuve, EpreuveRequest } from '../models/epreuve.model';

@Injectable({
  providedIn: 'root'
})
export class EpreuveService {
  private apiUrl = `${environment.apiUrl}/epreuves`;

  constructor(private http: HttpClient) {}

  creer(data: EpreuveRequest): Observable<Epreuve> {
    return this.http.post<Epreuve>(this.apiUrl, data);
  }

  listerParConcours(concoursId: number): Observable<Epreuve[]> {
    return this.http.get<Epreuve[]>(`${this.apiUrl}/concours/${concoursId}`);
  }
}