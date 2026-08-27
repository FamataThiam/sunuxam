package sn.isi.sunuxam.service;

import sn.isi.sunuxam.dto.CandidatureRequest;
import sn.isi.sunuxam.dto.CandidatureResponse;
import sn.isi.sunuxam.entity.Candidature;
import sn.isi.sunuxam.entity.Concours;
import sn.isi.sunuxam.entity.Utilisateur;
import sn.isi.sunuxam.repository.CandidatureRepository;
import sn.isi.sunuxam.repository.ConcoursRepository;
import sn.isi.sunuxam.repository.UtilisateurRepository;
import sn.isi.sunuxam.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidatureService {

    private final CandidatureRepository candidatureRepository;
    private final ConcoursRepository concoursRepository;
    private final UtilisateurRepository utilisateurRepository;

    public CandidatureResponse postuler(CandidatureRequest request, String emailCandidat) {
        Utilisateur candidat = utilisateurRepository.findByEmail(emailCandidat)
                .orElseThrow(() -> new BusinessException("Candidat non trouvé"));

        Concours concours = concoursRepository.findById(request.getConcoursId())
                .orElseThrow(() -> new BusinessException("Concours non trouvé"));

        if (candidatureRepository.findByCandidatIdAndConcoursId(candidat.getId(), concours.getId()).isPresent()) {
            throw new BusinessException("Vous avez déjà postulé à ce concours");
        }

        Candidature candidature = new Candidature();
        candidature.setCandidat(candidat);
        candidature.setConcours(concours);
        candidature.setDateSoumission(LocalDateTime.now());
        candidature.setStatut(Candidature.StatutCandidature.EN_ATTENTE);
        candidature.setDateMajStatut(LocalDateTime.now());

        candidatureRepository.save(candidature);

        return toResponse(candidature);
    }

    public List<CandidatureResponse> mesCandidatures(String emailCandidat) {
        Utilisateur candidat = utilisateurRepository.findByEmail(emailCandidat)
                .orElseThrow(() -> new BusinessException("Candidat non trouvé"));

        return candidatureRepository.findByCandidatId(candidat.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CandidatureResponse changerStatut(Long candidatureId, Candidature.StatutCandidature nouveauStatut) {
        Candidature candidature = candidatureRepository.findById(candidatureId)
                .orElseThrow(() -> new BusinessException("Candidature non trouvée"));

        candidature.setStatut(nouveauStatut);
        candidature.setDateMajStatut(LocalDateTime.now());

        candidatureRepository.save(candidature);

        return toResponse(candidature);
    }

    private CandidatureResponse toResponse(Candidature candidature) {
        return new CandidatureResponse(
                candidature.getId(),
                candidature.getCandidat().getId(),
                candidature.getCandidat().getNom() + " " + candidature.getCandidat().getPrenom(),
                candidature.getConcours().getId(),
                candidature.getConcours().getTitre(),
                candidature.getDateSoumission(),
                candidature.getStatut().name(),
                candidature.getDateMajStatut()
        );
    }

    public List<CandidatureResponse> listerParConcours(Long concoursId) {
        return candidatureRepository.findByConcoursId(concoursId)
                .stream()
                .map(this::toResponse)
                .toList();
    }
}