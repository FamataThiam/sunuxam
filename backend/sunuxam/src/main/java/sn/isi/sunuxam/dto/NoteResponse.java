package sn.isi.sunuxam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class NoteResponse {

    private Long id;
    private Long candidatureId;
    private String epreuveNom;
    private Double valeurNote;
    private LocalDateTime dateSaisie;
    private String adminSaisieNom;
}