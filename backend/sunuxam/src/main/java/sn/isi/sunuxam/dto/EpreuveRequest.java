package sn.isi.sunuxam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EpreuveRequest {

    @NotBlank(message = "Le nom de l'épreuve est obligatoire")
    private String nomEpreuve;

    @NotNull(message = "Le coefficient est obligatoire")
    @Positive(message = "Le coefficient doit être positif")
    private Double coefficient;

    @NotNull(message = "La durée est obligatoire")
    @Positive(message = "La durée doit être positive")
    private Integer duree;

    @NotNull(message = "L'identifiant du concours est obligatoire")
    private Long concoursId;
}