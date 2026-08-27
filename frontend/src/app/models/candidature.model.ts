export interface Candidature {
  id: number;
  candidatId: number;
  candidatNomComplet: string;
  concoursId: number;
  concoursTitre: string;
  dateSoumission: string;
  statut: string;
  dateMajStatut: string;
}

export interface CandidatureRequest {
  concoursId: number;
}