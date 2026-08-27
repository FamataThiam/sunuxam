import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Resultat } from '../models/resultat.model';

@Injectable({
  providedIn: 'root'
})
export class ResultatService {
  private apiUrl = `${environment.apiUrl}/resultats`;

  constructor(private http: HttpClient) {}

  generer(candidatureId: number): Observable<Resultat> {
    return this.http.post<Resultat>(`${this.apiUrl}/generer/${candidatureId}`, {});
  }

  publier(resultatId: number): Observable<Resultat> {
    return this.http.patch<Resultat>(`${this.apiUrl}/${resultatId}/publier`, {});
  }

  getByCandidature(candidatureId: number): Observable<Resultat> {
    return this.http.get<Resultat>(`${this.apiUrl}/candidature/${candidatureId}`);
  }
}