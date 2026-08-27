package sn.isi.sunuxam.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import sn.isi.sunuxam.entity.Candidature;

@Getter
@Setter
public class ChangerStatutRequest {

    @NotNull(message = "Le statut est obligatoire")
    private Candidature.StatutCandidature statut;
}