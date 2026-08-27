package sn.isi.sunuxam.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class PieceJustificativeResponse {

    private Long id;
    private Long candidatureId;
    private String typePiece;
    private String urlFichier;
    private LocalDateTime dateUpload;
}