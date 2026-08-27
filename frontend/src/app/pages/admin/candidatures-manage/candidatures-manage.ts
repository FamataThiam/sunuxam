import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ConcoursService } from '../../../core/concours.service';
import { CandidatureService } from '../../../core/candidature.service';
import { Concours } from '../../../models/concours.model';
import { Candidature } from '../../../models/candidature.model';
import { ToastService } from '../../../core/toast.service';

@Component({
  selector: 'app-candidatures-manage',
  imports: [CommonModule],
  templateUrl: './candidatures-manage.html',
  styleUrl: './candidatures-manage.css'
})
export class CandidaturesManage implements OnInit {
  concoursListe = signal<Concours[]>([]);
  candidaturesListe = signal<Candidature[]>([]);
  selectedConcoursId = signal<number | null>(null);
  isLoading = signal(true);
  updatingId = signal<number | null>(null);

  private progression: Record<string, string> = {
    'EN_ATTENTE': 'DOSSIER_COMPLET',
    'DOSSIER_COMPLET': 'EN_ATTENTE_DELIBERATION',
    'EN_ATTENTE_DELIBERATION': 'ADMIS'
  };

  private labels: Record<string, string> = {
    'EN_ATTENTE': 'En attente',
    'DOSSIER_COMPLET': 'Dossier complet',
    'EN_ATTENTE_DELIBERATION': 'En délibération',
    'ADMIS': 'Admis',
    'REFUSE': 'Refusé'
  };

  constructor(
    private concoursService: ConcoursService,
    private candidatureService: CandidatureService,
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
    this.candidatureService.listerParConcours(concoursId).subscribe({
      next: (data) => this.candidaturesListe.set(data)
    });
  }

  getNextStatut(statutActuel: string): string | null {
    return this.progression[statutActuel] ?? null;
  }

  getNextLabel(statutActuel: string): string {
    const next = this.getNextStatut(statutActuel);
    return next ? this.labels[next] : '';
  }

  getLabel(statut: string): string {
    return this.labels[statut] ?? statut;
  }

  isFinal(statut: string): boolean {
    return statut === 'ADMIS' || statut === 'REFUSE';
  }

  avancerStatut(candidature: Candidature): void {
    const next = this.getNextStatut(candidature.statut);
    if (!next) return;
    this.updateStatut(candidature, next);
  }

  refuser(candidature: Candidature): void {
    this.updateStatut(candidature, 'REFUSE');
  }

  private updateStatut(candidature: Candidature, nouveauStatut: string): void {
    this.updatingId.set(candidature.id);
    this.candidatureService.changerStatut(candidature.id, nouveauStatut).subscribe({
      next: (updated) => {
        this.updatingId.set(null);
        this.toastService.success('Statut mis à jour !');
        this.candidaturesListe.update(list =>
          list.map(c => c.id === updated.id ? updated : c)
        );
      },
      error: (err) => {
        this.updatingId.set(null);
        this.toastService.error(err.error?.message || 'Erreur lors de la mise à jour');
      }
    });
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