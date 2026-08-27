package sn.isi.sunuxam.controller;

import sn.isi.sunuxam.dto.PieceJustificativeResponse;
import sn.isi.sunuxam.entity.PieceJustificative;
import sn.isi.sunuxam.service.FileStorageService;
import sn.isi.sunuxam.service.PieceJustificativeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/pieces-justificatives")
@RequiredArgsConstructor
public class PieceJustificativeController {

    private final PieceJustificativeService pieceJustificativeService;
    private final FileStorageService fileStorageService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PieceJustificativeResponse> uploader(
            @RequestParam("candidatureId") Long candidatureId,
            @RequestParam("typePiece") PieceJustificative.TypePiece typePiece,
            @RequestParam("file") MultipartFile file
    ) {
        return ResponseEntity.ok(pieceJustificativeService.uploader(candidatureId, typePiece, file));
    }

    @GetMapping("/candidature/{candidatureId}")
    public ResponseEntity<List<PieceJustificativeResponse>> listerParCandidature(@PathVariable Long candidatureId) {
        return ResponseEntity.ok(pieceJustificativeService.listerParCandidature(candidatureId));
    }

    @GetMapping("/telecharger/{nomFichier}")
    public ResponseEntity<org.springframework.core.io.Resource> telecharger(@PathVariable String nomFichier) {
        org.springframework.core.io.Resource fichier = fileStorageService.chargerFichier(nomFichier);

        return ResponseEntity.ok()
                .header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fichier.getFilename() + "\"")
                .body(fichier);
    }
}