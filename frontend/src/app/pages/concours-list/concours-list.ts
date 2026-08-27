import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ConcoursService } from '../../core/concours.service';
import { Concours } from '../../models/concours.model';
import { AuthService } from '../../core/auth.service';
import { CandidatureService } from '../../core/candidature.service';
import { ToastService } from '../../core/toast.service';

@Component({
  selector: 'app-concours-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './concours-list.html',
  styleUrl: './concours-list.css'
})
export class ConcoursList implements OnInit {
  concoursListe = signal<Concours[]>([]);
  isLoading = signal(true);
  selectedConcours = signal<Concours | null>(null);
  isPostulating = signal(false);

  constructor(
    private concoursService: ConcoursService,
    private candidatureService: CandidatureService,
    public authService: AuthService,
    private toastService: ToastService
  ) {}

  ngOnInit(): void {
    this.concoursService.listerTous().subscribe({
      next: (data) => {
        this.concoursListe.set(data);
        this.isLoading.set(false);
      },
      error: () => {
        this.isLoading.set(false);
      }
    });
  }

  openModal(concours: Concours): void {
    this.selectedConcours.set(concours);
  }

  closeModal(): void {
    this.selectedConcours.set(null);
  }

  postuler(concoursId: number): void {
    this.isPostulating.set(true);
    this.candidatureService.postuler({ concoursId }).subscribe({
      next: () => {
        this.isPostulating.set(false);
        this.toastService.success('Candidature envoyée avec succès !');
        this.closeModal();
      },
      error: (err) => {
        this.isPostulating.set(false);
        this.toastService.error(err.error?.message || 'Erreur lors de la candidature');
      }
    });
  }

  getStatutColor(statut: string): string {
    switch (statut) {
      case 'OUVERT': return 'bg-emerald-100 text-emerald-700';
      case 'FERME': return 'bg-red-100 text-red-700';
      case 'RESULTATS_PUBLIES': return 'bg-blue-100 text-blue-700';
      default: return 'bg-gray-100 text-gray-700';
    }
  }
}