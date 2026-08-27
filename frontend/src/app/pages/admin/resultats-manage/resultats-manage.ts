import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ConcoursService } from '../../../core/concours.service';
import { CandidatureService } from '../../../core/candidature.service';
import { ResultatService } from '../../../core/resultat.service';
import { Concours } from '../../../models/concours.model';
import { Candidature } from '../../../models/candidature.model';
import { Resultat } from '../../../models/resultat.model';
import { ToastService } from '../../../core/toast.service';

@Component({
  selector: 'app-resultats-manage',
  imports: [CommonModule],
  templateUrl: './resultats-manage.html',
  styleUrl: './resultats-manage.css'
})
export class ResultatsManage implements OnInit {
  concoursListe = signal<Concours[]>([]);
  candidaturesListe = signal<Candidature[]>([]);
  resultats = signal<Map<number, Resultat>>(new Map());
  selectedConcoursId = signal<number | null>(null);
  isLoading = signal(true);
  processingId = signal<number | null>(null);

  constructor(
    private concoursService: ConcoursService,
    private candidatureService: CandidatureService,
    private resultatService: ResultatService,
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
      next: (data) => {
        this.candidaturesListe.set(data);
        data.forEach(c => this.loadResultat(c.id));
      }
    });
  }

  loadResultat(candidatureId: number): void {
    this.resultatService.getByCandidature(candidatureId).subscribe({
      next: (resultat) => {
        this.resultats.update(map => {
          const newMap = new Map(map);
          newMap.set(candidatureId, resultat);
          return newMap;
        });
      },
      error: () => {
      
      }
    });
  }

  getResultat(candidatureId: number): Resultat | undefined {
    return this.resultats().get(candidatureId);
  }

  genererResultat(candidature: Candidature): void {
    this.processingId.set(candidature.id);
    this.resultatService.generer(candidature.id).subscribe({
      next: (resultat) => {
        this.processingId.set(null);
        this.toastService.success('Résultat calculé !');
        this.resultats.update(map => {
          const newMap = new Map(map);
          newMap.set(candidature.id, resultat);
          return newMap;
        });
      },
      error: (err) => {
        this.processingId.set(null);
        this.toastService.error(err.error?.message || 'Erreur lors du calcul');
      }
    });
  }

  publier(resultat: Resultat): void {
    this.processingId.set(resultat.candidatureId);
    this.resultatService.publier(resultat.id).subscribe({
      next: (updated) => {
        this.processingId.set(null);
        this.toastService.success('Résultat publié !');
        this.resultats.update(map => {
          const newMap = new Map(map);
          newMap.set(updated.candidatureId, updated);
          return newMap;
        });
      },
      error: (err) => {
        this.processingId.set(null);
        this.toastService.error(err.error?.message || 'Erreur lors de la publication');
      }
    });
  }

  getMentionColor(mention: string): string {
    switch (mention) {
      case 'ADMIS': return 'bg-emerald-100 text-emerald-700';
      case 'LISTE_ATTENTE': return 'bg-orange-100 text-orange-700';
      case 'REFUSE': return 'bg-red-100 text-red-700';
      default: return 'bg-gray-100 text-gray-700';
    }
  }
}