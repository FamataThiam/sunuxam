import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ConcoursService } from '../../../core/concours.service';
import { CandidatureService } from '../../../core/candidature.service';
import { EpreuveService } from '../../../core/epreuve.service';
import { NoteService } from '../../../core/note.service';
import { Concours } from '../../../models/concours.model';
import { Candidature } from '../../../models/candidature.model';
import { Epreuve } from '../../../models/epreuve.model';
import { Note, NoteRequest } from '../../../models/note.model';
import { ToastService } from '../../../core/toast.service';

@Component({
  selector: 'app-notes-manage',
  imports: [CommonModule, FormsModule],
  templateUrl: './notes-manage.html',
  styleUrl: './notes-manage.css'
})
export class NotesManage implements OnInit {
  concoursListe = signal<Concours[]>([]);
  candidaturesListe = signal<Candidature[]>([]);
  epreuvesListe = signal<Epreuve[]>([]);
  notesListe = signal<Note[]>([]);

  selectedConcoursId = signal<number | null>(null);
  selectedCandidature = signal<Candidature | null>(null);

  isLoading = signal(true);
  isSaving = signal(false);

  noteForm: { epreuveId: number | null; valeurNote: number | null } = { epreuveId: null, valeurNote: null };

  constructor(
    private concoursService: ConcoursService,
    private candidatureService: CandidatureService,
    private epreuveService: EpreuveService,
    private noteService: NoteService,
    private toastService: ToastService
  ) {}

  ngOnInit(): void {
    this.concoursService.listerTous().subscribe({
      next: (data) => {
        this.concoursListe.set(data);
        this.isLoading.set(false);
        if (data.length > 0) {
          this.selectConcours(data[0].id);
        }
      },
      error: () => this.isLoading.set(false)
    });
  }

  selectConcours(concoursId: number): void {
    this.selectedConcoursId.set(concoursId);
    this.selectedCandidature.set(null);
    this.candidatureService.listerParConcours(concoursId).subscribe({
      next: (data) => this.candidaturesListe.set(data)
    });
    this.epreuveService.listerParConcours(concoursId).subscribe({
      next: (data) => this.epreuvesListe.set(data)
    });
  }

  selectCandidature(candidature: Candidature): void {
    this.selectedCandidature.set(candidature);
    this.noteForm = { epreuveId: this.epreuvesListe()[0]?.id ?? null, valeurNote: null };
    this.loadNotes(candidature.id);
  }

  loadNotes(candidatureId: number): void {
    this.noteService.listerParCandidature(candidatureId).subscribe({
      next: (data) => this.notesListe.set(data)
    });
  }

  onSubmitNote(): void {
    const candidature = this.selectedCandidature();
    if (!candidature || !this.noteForm.epreuveId || this.noteForm.valeurNote === null) return;

    const request: NoteRequest = {
      candidatureId: candidature.id,
      epreuveId: this.noteForm.epreuveId,
      valeurNote: this.noteForm.valeurNote
    };

    this.isSaving.set(true);
    this.noteService.saisir(request).subscribe({
      next: () => {
        this.isSaving.set(false);
        this.toastService.success('Note enregistrée !');
        this.noteForm.valeurNote = null;
        this.loadNotes(candidature.id);
      },
      error: (err) => {
        this.isSaving.set(false);
        this.toastService.error(err.error?.message || 'Erreur lors de la saisie');
      }
    });
  }

  closeDetail(): void {
    this.selectedCandidature.set(null);
  }
}