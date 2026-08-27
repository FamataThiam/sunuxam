package sn.isi.sunuxam.service;

import sn.isi.sunuxam.dto.EpreuveRequest;
import sn.isi.sunuxam.dto.EpreuveResponse;
import sn.isi.sunuxam.entity.Concours;
import sn.isi.sunuxam.entity.Epreuve;
import sn.isi.sunuxam.repository.ConcoursRepository;
import sn.isi.sunuxam.repository.EpreuveRepository;
import sn.isi.sunuxam.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EpreuveService {

    private final EpreuveRepository epreuveRepository;
    private final ConcoursRepository concoursRepository;

    public EpreuveResponse creerEpreuve(EpreuveRequest request) {
        Concours concours = concoursRepository.findById(request.getConcoursId())
                .orElseThrow(() -> new BusinessException("Concours non trouvé"));

        Epreuve epreuve = new Epreuve();
        epreuve.setNomEpreuve(request.getNomEpreuve());
        epreuve.setCoefficient(request.getCoefficient());
        epreuve.setDuree(request.getDuree());
        epreuve.setConcours(concours);

        epreuveRepository.save(epreuve);

        return toResponse(epreuve);
    }

    public List<EpreuveResponse> listerParConcours(Long concoursId) {
        return epreuveRepository.findByConcoursId(concoursId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private EpreuveResponse toResponse(Epreuve epreuve) {
        return new EpreuveResponse(
                epreuve.getId(),
                epreuve.getNomEpreuve(),
                epreuve.getCoefficient(),
                epreuve.getDuree(),
                epreuve.getConcours().getId(),
                epreuve.getConcours().getTitre()
        );
    }
}