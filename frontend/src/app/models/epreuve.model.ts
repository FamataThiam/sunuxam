export interface Epreuve {
  id: number;
  nomEpreuve: string;
  coefficient: number;
  duree: number;
  concoursId: number;
  concoursTitre: string;
}

export interface EpreuveRequest {
  nomEpreuve: string;
  coefficient: number;
  duree: number;
  concoursId: number;
}