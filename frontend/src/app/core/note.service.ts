import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';
import { Note, NoteRequest } from '../models/note.model';

@Injectable({
  providedIn: 'root'
})
export class NoteService {
  private apiUrl = `${environment.apiUrl}/notes`;

  constructor(private http: HttpClient) {}

  saisir(data: NoteRequest): Observable<Note> {
    return this.http.post<Note>(this.apiUrl, data);
  }

  listerParCandidature(candidatureId: number): Observable<Note[]> {
    return this.http.get<Note[]>(`${this.apiUrl}/candidature/${candidatureId}`);
  }
}