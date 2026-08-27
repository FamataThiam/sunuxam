export interface AuthResponse {
  token: string;
  id: number;
  nom: string;
  prenom: string;
  email: string;
  role: 'ADMIN' | 'CANDIDAT';
}

export interface RegisterRequest {
  nom: string;
  prenom: string;
  email: string;
  telephone: string;
  motDePasse: string;
}

export interface LoginRequest {
  email: string;
  motDePasse: string;
}