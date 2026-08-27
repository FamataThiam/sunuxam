package sn.isi.sunuxam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EpreuveResponse {

    private Long id;
    private String nomEpreuve;
    private Double coefficient;
    private Integer duree;
    private Long concoursId;
    private String concoursTitre;
}