import { Routes } from '@angular/router';
import { Home } from './pages/home/home';
import { Login } from './pages/auth/login/login';
import { Register } from './pages/auth/register/register';
import { ConcoursList } from './pages/concours-list/concours-list';
import { Dashboard as CandidatDashboard } from './pages/candidat/dashboard/dashboard';
import { AdminLayout } from './pages/admin/admin-layout/admin-layout';
import { Dashboard as AdminDashboard } from './pages/admin/dashboard/dashboard';
import { ConcoursManage } from './pages/admin/concours-manage/concours-manage';
import { EpreuvesManage } from './pages/admin/epreuves-manage/epreuves-manage';
import { CandidaturesManage } from './pages/admin/candidatures-manage/candidatures-manage';
import { NotesManage } from './pages/admin/notes-manage/notes-manage';
import { ResultatsManage } from './pages/admin/resultats-manage/resultats-manage';

export const routes: Routes = [
  { path: '', component: Home },
  { path: 'login', component: Login },
  { path: 'register', component: Register },
  { path: 'concours', component: ConcoursList },
  { path: 'candidat/dashboard', component: CandidatDashboard },
  {
    path: 'admin',
    component: AdminLayout,
    children: [
      { path: 'dashboard', component: AdminDashboard },
      { path: 'concours', component: ConcoursManage },
      { path: 'epreuves', component: EpreuvesManage },
      { path: 'notes', component: NotesManage },
      { path: 'resultats', component: ResultatsManage },
      { path: 'candidatures', component: CandidaturesManage },
    ]
  },
];