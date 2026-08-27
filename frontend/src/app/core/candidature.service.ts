import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Candidature, CandidatureRequest } from '../models/candidature.model';

@Injectable({
  providedIn: 'root'
})
export class CandidatureService {
  private apiUrl = `${environment.apiUrl}/candidatures`;

  constructor(private http: HttpClient) {}

  postuler(data: CandidatureRequest): Observable<Candidature> {
    return this.http.post<Candidature>(this.apiUrl, data);
  }

  mesCandidatures(): Observable<Candidature[]> {
    return this.http.get<Candidature[]>(`${this.apiUrl}/mes-candidatures`);
  }

  listerParConcours(concoursId: number): Observable<Candidature[]> {
    return this.http.get<Candidature[]>(`${this.apiUrl}/concours/${concoursId}`);
  }

  changerStatut(id: number, statut: string): Observable<Candidature> {
    return this.http.patch<Candidature>(`${this.apiUrl}/${id}/statut`, { statut });
  }
}