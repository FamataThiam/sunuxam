import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, RouterLinkActive } from '@angular/router';
import { AuthService } from '../../core/auth.service';

@Component({
  selector: 'app-admin-sidebar',
  imports: [CommonModule, RouterLink, RouterLinkActive],
  templateUrl: './admin-sidebar.html',
  styleUrl: './admin-sidebar.css'
})
export class AdminSidebar {
  menuItems = [
    { label: 'Tableau de bord', path: '/admin/dashboard', icon: 'dashboard' },
    { label: 'Concours', path: '/admin/concours', icon: 'concours' },
    { label: 'Épreuves', path: '/admin/epreuves', icon: 'epreuves' },
    { label: 'Candidatures', path: '/admin/candidatures', icon: 'candidatures' },
    { label: 'Notes', path: '/admin/notes', icon: 'notes' },
    { label: 'Résultats', path: '/admin/resultats', icon: 'resultats' },
  ];

  constructor(public authService: AuthService) {}

  logout(): void {
    this.authService.logout();
  }
}