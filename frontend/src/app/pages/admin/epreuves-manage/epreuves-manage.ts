import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ConcoursService } from '../../../core/concours.service';
import { EpreuveService } from '../../../core/epreuve.service';
import { Concours } from '../../../models/concours.model';
import { Epreuve, EpreuveRequest } from '../../../models/epreuve.model';
import { ToastService } from '../../../core/toast.service';

@Component({
  selector: 'app-epreuves-manage',
  imports: [CommonModule, FormsModule],
  templateUrl: './epreuves-manage.html',
  styleUrl: './epreuves-manage.css'
})
export class EpreuvesManage implements OnInit {
  concoursListe = signal<Concours[]>([]);
  epreuvesListe = signal<Epreuve[]>([]);
  selectedConcoursId = signal<number | null>(null);
  isLoading = signal(true);
  isModalOpen = signal(false);
  isSaving = signal(false);

  newEpreuve: EpreuveRequest = this.emptyForm();

  constructor(
    private concoursService: ConcoursService,
    private epreuveService: EpreuveService,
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
    this.epreuveService.listerParConcours(concoursId).subscribe({
      next: (data) => this.epreuvesListe.set(data)
    });
  }

  openModal(): void {
    this.newEpreuve = this.emptyForm();
    if (this.selectedConcoursId()) {
      this.newEpreuve.concoursId = this.selectedConcoursId()!;
    }
    this.isModalOpen.set(true);
  }

  closeModal(): void {
    this.isModalOpen.set(false);
  }

  onSubmit(): void {
    this.isSaving.set(true);
    this.epreuveService.creer(this.newEpreuve).subscribe({
      next: () => {
        this.isSaving.set(false);
        this.toastService.success('Épreuve ajoutée avec succès !');
        this.closeModal();
        this.selectConcours(this.newEpreuve.concoursId);
      },
      error: (err) => {
        this.isSaving.set(false);
        this.toastService.error(err.error?.message || 'Erreur lors de la création');
      }
    });
  }

  private emptyForm(): EpreuveRequest {
    return {
      nomEpreuve: '',
      coefficient: 1,
      duree: 60,
      concoursId: 0
    };
  }
}