import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ConcoursService } from '../../../core/concours.service';
import { Concours, ConcoursRequest } from '../../../models/concours.model';
import { ToastService } from '../../../core/toast.service';

@Component({
  selector: 'app-concours-manage',
  imports: [CommonModule, FormsModule],
  templateUrl: './concours-manage.html',
  styleUrl: './concours-manage.css'
})
export class ConcoursManage implements OnInit {
  concoursListe = signal<Concours[]>([]);
  isLoading = signal(true);
  isModalOpen = signal(false);
  isSaving = signal(false);

  newConcours: ConcoursRequest = this.emptyForm();

  constructor(
    private concoursService: ConcoursService,
    private toastService: ToastService
  ) {}

  ngOnInit(): void {
    this.loadConcours();
  }

  loadConcours(): void {
    this.isLoading.set(true);
    this.concoursService.listerTous().subscribe({
      next: (data) => {
        this.concoursListe.set(data);
        this.isLoading.set(false);
      },
      error: () => this.isLoading.set(false)
    });
  }

  openModal(): void {
    this.newConcours = this.emptyForm();
    this.isModalOpen.set(true);
  }

  closeModal(): void {
    this.isModalOpen.set(false);
  }

  onSubmit(): void {
    this.isSaving.set(true);
    this.concoursService.creer(this.newConcours).subscribe({
      next: () => {
        this.isSaving.set(false);
        this.toastService.success('Concours créé avec succès !');
        this.closeModal();
        this.loadConcours();
      },
      error: (err) => {
        this.isSaving.set(false);
        this.toastService.error(err.error?.message || 'Erreur lors de la création');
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

  private emptyForm(): ConcoursRequest {
    return {
      titre: '',
      description: '',
      dateDebutInscription: '',
      dateLimiteInscription: '',
      dateDeliberation: ''
    };
  }
}