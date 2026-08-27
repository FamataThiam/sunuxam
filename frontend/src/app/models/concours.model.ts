export interface Concours {
  id: number;
  titre: string;
  description: string;
  dateDebutInscription: string;
  dateLimiteInscription: string;
  dateDeliberation: string;
  statut: string;
  adminCreateurNom: string;
}

export interface ConcoursRequest {
  titre: string;
  description: string;
  dateDebutInscription: string;
  dateLimiteInscription: string;
  dateDeliberation: string;
}