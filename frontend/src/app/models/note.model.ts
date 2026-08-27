export interface Note {
  id: number;
  candidatureId: number;
  epreuveNom: string;
  valeurNote: number;
  dateSaisie: string;
  adminSaisieNom: string;
}

export interface NoteRequest {
  candidatureId: number;
  epreuveId: number;
  valeurNote: number;
}