package sn.isi.sunuxam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ConcoursResponse {

    private Long id;
    private String titre;
    private String description;
    private LocalDateTime dateDebutInscription;
    private LocalDateTime dateLimiteInscription;
    private LocalDateTime dateDeliberation;
    private String statut;
    private String adminCreateurNom;
}