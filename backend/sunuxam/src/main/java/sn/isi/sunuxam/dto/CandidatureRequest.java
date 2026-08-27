package sn.isi.sunuxam.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidatureRequest {

    @NotNull(message = "L'identifiant du concours est obligatoire")
    private Long concoursId;
}