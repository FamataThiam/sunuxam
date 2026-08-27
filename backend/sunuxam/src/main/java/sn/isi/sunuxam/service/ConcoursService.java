package sn.isi.sunuxam.service;

import sn.isi.sunuxam.dto.ConcoursRequest;
import sn.isi.sunuxam.dto.ConcoursResponse;
import sn.isi.sunuxam.entity.Concours;
import sn.isi.sunuxam.entity.Utilisateur;
import sn.isi.sunuxam.repository.ConcoursRepository;
import sn.isi.sunuxam.repository.UtilisateurRepository;
import sn.isi.sunuxam.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConcoursService {

    private final ConcoursRepository concoursRepository;
    private final UtilisateurRepository utilisateurRepository;

    public ConcoursResponse creerConcours(ConcoursRequest request, String emailAdmin) {
        Utilisateur admin = utilisateurRepository.findByEmail(emailAdmin)
                .orElseThrow(() -> new BusinessException("Admin non trouvé"));

        Concours concours = new Concours();
        concours.setTitre(request.getTitre());
        concours.setDescription(request.getDescription());
        concours.setDateDebutInscription(request.getDateDebutInscription());
        concours.setDateLimiteInscription(request.getDateLimiteInscription());
        concours.setDateDeliberation(request.getDateDeliberation());
        concours.setStatut(Concours.StatutConcours.OUVERT);
        concours.setAdminCreateur(admin);

        concoursRepository.save(concours);

        return toResponse(concours);
    }

    public List<ConcoursResponse> listerTous() {
        return concoursRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ConcoursResponse getById(Long id) {
        Concours concours = concoursRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Concours non trouvé"));
        return toResponse(concours);
    }

    private ConcoursResponse toResponse(Concours concours) {
        return new ConcoursResponse(
                concours.getId(),
                concours.getTitre(),
                concours.getDescription(),
                concours.getDateDebutInscription(),
                concours.getDateLimiteInscription(),
                concours.getDateDeliberation(),
                concours.getStatut().name(),
                concours.getAdminCreateur().getNom() + " " + concours.getAdminCreateur().getPrenom()
        );
    }
}