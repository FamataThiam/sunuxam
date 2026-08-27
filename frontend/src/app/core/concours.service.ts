import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Concours, ConcoursRequest } from '../models/concours.model';

@Injectable({
  providedIn: 'root'
})
export class ConcoursService {
  private apiUrl = `${environment.apiUrl}/concours`;

  constructor(private http: HttpClient) {}

  listerTous(): Observable<Concours[]> {
    return this.http.get<Concours[]>(this.apiUrl);
  }

  getById(id: number): Observable<Concours> {
    return this.http.get<Concours>(`${this.apiUrl}/${id}`);
  }

  creer(data: ConcoursRequest): Observable<Concours> {
    return this.http.post<Concours>(this.apiUrl, data);
  }
}