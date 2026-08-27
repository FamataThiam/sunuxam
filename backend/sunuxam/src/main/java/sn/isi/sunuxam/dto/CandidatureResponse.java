package sn.isi.sunuxam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class CandidatureResponse {

    private Long id;
    private Long candidatId;
    private String candidatNomComplet;
    private Long concoursId;
    private String concoursTitre;
    private LocalDateTime dateSoumission;
    private String statut;
    private LocalDateTime dateMajStatut;
}