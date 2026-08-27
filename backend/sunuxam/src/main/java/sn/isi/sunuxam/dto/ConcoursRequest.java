package sn.isi.sunuxam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ConcoursRequest {

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    private String description;

    @NotNull(message = "La date de début d'inscription est obligatoire")
    private LocalDateTime dateDebutInscription;

    @NotNull(message = "La date limite d'inscription est obligatoire")
    private LocalDateTime dateLimiteInscription;

    private LocalDateTime dateDeliberation;
}