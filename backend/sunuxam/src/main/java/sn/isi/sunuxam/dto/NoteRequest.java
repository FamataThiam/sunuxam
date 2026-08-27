package sn.isi.sunuxam.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NoteRequest {

    @NotNull(message = "L'identifiant de la candidature est obligatoire")
    private Long candidatureId;

    @NotNull(message = "L'identifiant de l'épreuve est obligatoire")
    private Long epreuveId;

    @NotNull(message = "La valeur de la note est obligatoire")
    private Double valeurNote;
}