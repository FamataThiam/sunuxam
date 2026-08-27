import { Component, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ConcoursService } from '../../../core/concours.service';
import { Concours } from '../../../models/concours.model';

@Component({
  selector: 'app-dashboard',
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class Dashboard implements OnInit {
  concoursListe = signal<Concours[]>([]);
  isLoading = signal(true);

  constructor(private concoursService: ConcoursService) {}

  ngOnInit(): void {
    this.concoursService.listerTous().subscribe({
      next: (data) => {
        this.concoursListe.set(data);
        this.isLoading.set(false);
      },
      error: () => this.isLoading.set(false)
    });
  }

  get concoursOuverts(): number {
    return this.concoursListe().filter(c => c.statut === 'OUVERT').length;
  }
}