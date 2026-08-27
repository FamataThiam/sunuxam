package sn.isi.sunuxam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ResultatResponse {

    private Long id;
    private Long candidatureId;
    private String candidatNomComplet;
    private String concoursTitre;
    private Double moyenneGenerale;
    private String mention;
    private LocalDateTime datePublication;
    private Boolean estPublie;
}