import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { PieceJustificative } from '../models/piece-justificative.model';

@Injectable({
  providedIn: 'root'
})
export class PieceJustificativeService {
  private apiUrl = `${environment.apiUrl}/pieces-justificatives`;

  constructor(private http: HttpClient) {}

  uploader(candidatureId: number, typePiece: string, file: File): Observable<PieceJustificative> {
    const formData = new FormData();
    formData.append('candidatureId', candidatureId.toString());
    formData.append('typePiece', typePiece);
    formData.append('file', file);

    return this.http.post<PieceJustificative>(this.apiUrl, formData);
  }

  listerParCandidature(candidatureId: number): Observable<PieceJustificative[]> {
    return this.http.get<PieceJustificative[]>(`${this.apiUrl}/candidature/${candidatureId}`);
  }

  getTelechargementUrl(nomFichier: string): string {
    return `${this.apiUrl}/telecharger/${nomFichier}`;
  }
}