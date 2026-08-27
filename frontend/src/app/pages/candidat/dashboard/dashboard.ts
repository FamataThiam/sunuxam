import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CandidatureService } from '../../../core/candidature.service';
import { PieceJustificativeService } from '../../../core/piece-justificative.service';
import { ResultatService } from '../../../core/resultat.service';
import { Candidature } from '../../../models/candidature.model';
import { PieceJustificative } from '../../../models/piece-justificative.model';
import { Resultat } from '../../../models/resultat.model';
import { ToastService } from '../../../core/toast.service';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-dashboard',
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class Dashboard implements OnInit {
  candidatures = signal<Candidature[]>([]);
  isLoading = signal(true);

  selectedCandidature = signal<Candidature | null>(null);
  piecesListe = signal<PieceJustificative[]>([]);
  resultat = signal<Resultat | null>(null);

  isUploading = signal(false);
  typePieceSelect = 'CV';

  constructor(
    private candidatureService: CandidatureService,
    private pieceService: PieceJustificativeService,
    private resultatService: ResultatService,
    public toastService: ToastService
  ) {}

  ngOnInit(): void {
    this.candidatureService.mesCandidatures().subscribe({
      next: (data) => {
        this.candidatures.set(data);
        this.isLoading.set(false);
      },
      error: () => this.isLoading.set(false)
    });
  }

  openDetail(candidature: Candidature): void {
    this.selectedCandidature.set(candidature);
    this.resultat.set(null);
    this.loadPieces(candidature.id);

    this.resultatService.getByCandidature(candidature.id).subscribe({
      next: (data) => this.resultat.set(data),
      error: () => {}
    });
  }

  closeDetail(): void {
    this.selectedCandidature.set(null);
  }

  loadPieces(candidatureId: number): void {
    this.pieceService.listerParCandidature(candidatureId).subscribe({
      next: (data) => this.piecesListe.set(data)
    });
  }

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const candidature = this.selectedCandidature();
    if (!input.files || input.files.length === 0 || !candidature) return;

    const file = input.files[0];
    this.isUploading.set(true);

    this.pieceService.uploader(candidature.id, this.typePieceSelect, file).subscribe({
      next: () => {
        this.isUploading.set(false);
        this.toastService.success('Document envoyé avec succès !');
        this.loadPieces(candidature.id);
        input.value = '';
      },
      error: (err) => {
        this.isUploading.set(false);
        this.toastService.error(err.error?.message || 'Erreur lors de l\'envoi');
      }
    });
  }

  getTelechargementUrl(nomFichier: string): string {
    return this.pieceService.getTelechargementUrl(nomFichier);
  }

  getStatutColor(statut: string): string {
    switch (statut) {
      case 'ADMIS': return 'bg-emerald-100 text-emerald-700';
      case 'REFUSE': return 'bg-red-100 text-red-700';
      case 'DOSSIER_COMPLET': return 'bg-blue-100 text-blue-700';
      case 'EN_ATTENTE_DELIBERATION': return 'bg-orange-100 text-orange-700';
      default: return 'bg-gray-100 text-gray-700';
    }
  }
}