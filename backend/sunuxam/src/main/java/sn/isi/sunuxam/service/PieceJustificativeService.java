package sn.isi.sunuxam.service;

import sn.isi.sunuxam.dto.PieceJustificativeResponse;
import sn.isi.sunuxam.entity.Candidature;
import sn.isi.sunuxam.entity.PieceJustificative;
import sn.isi.sunuxam.exception.BusinessException;
import sn.isi.sunuxam.repository.CandidatureRepository;
import sn.isi.sunuxam.repository.PieceJustificativeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PieceJustificativeService {

    private final PieceJustificativeRepository pieceJustificativeRepository;
    private final CandidatureRepository candidatureRepository;
    private final FileStorageService fileStorageService;

    public PieceJustificativeResponse uploader(Long candidatureId, PieceJustificative.TypePiece typePiece, MultipartFile file) {
        Candidature candidature = candidatureRepository.findById(candidatureId)
                .orElseThrow(() -> new BusinessException("Candidature non trouvée"));

        String nomFichier = fileStorageService.storeFile(file);

        PieceJustificative piece = new PieceJustificative();
        piece.setCandidature(candidature);
        piece.setTypePiece(typePiece);
        piece.setUrlFichier(nomFichier);
        piece.setDateUpload(LocalDateTime.now());

        pieceJustificativeRepository.save(piece);

        return toResponse(piece);
    }

    public List<PieceJustificativeResponse> listerParCandidature(Long candidatureId) {
        return pieceJustificativeRepository.findByCandidatureId(candidatureId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PieceJustificativeResponse toResponse(PieceJustificative piece) {
        return new PieceJustificativeResponse(
                piece.getId(),
                piece.getCandidature().getId(),
                piece.getTypePiece().name(),
                piece.getUrlFichier(),
                piece.getDateUpload()
        );
    }
}