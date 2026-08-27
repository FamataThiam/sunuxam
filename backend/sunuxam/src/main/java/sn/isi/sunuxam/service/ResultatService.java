package sn.isi.sunuxam.service;

import sn.isi.sunuxam.dto.ResultatResponse;
import sn.isi.sunuxam.entity.Candidature;
import sn.isi.sunuxam.entity.Note;
import sn.isi.sunuxam.entity.Resultat;
import sn.isi.sunuxam.exception.BusinessException;
import sn.isi.sunuxam.repository.CandidatureRepository;
import sn.isi.sunuxam.repository.NoteRepository;
import sn.isi.sunuxam.repository.ResultatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResultatService {

    private final ResultatRepository resultatRepository;
    private final CandidatureRepository candidatureRepository;
    private final NoteRepository noteRepository;

    public ResultatResponse genererResultat(Long candidatureId) {
        Candidature candidature = candidatureRepository.findById(candidatureId)
                .orElseThrow(() -> new BusinessException("Candidature non trouvée"));

        List<Note> notes = noteRepository.findByCandidatureId(candidatureId);

        if (notes.isEmpty()) {
            throw new BusinessException("Aucune note saisie pour cette candidature");
        }

        double sommeNotesPonderees = 0;
        double sommeCoefficients = 0;

        for (Note note : notes) {
            double coefficient = note.getEpreuve().getCoefficient();
            sommeNotesPonderees += note.getValeurNote() * coefficient;
            sommeCoefficients += coefficient;
        }

        double moyenne = sommeNotesPonderees / sommeCoefficients;

        Resultat resultat = resultatRepository.findByCandidatureId(candidatureId)
                .orElse(new Resultat());

        resultat.setCandidature(candidature);
        resultat.setMoyenneGenerale(moyenne);
        resultat.setMention(determinerMention(moyenne));
        resultat.setEstPublie(false);

        resultatRepository.save(resultat);

        return toResponse(resultat);
    }

    public ResultatResponse publierResultat(Long resultatId) {
        Resultat resultat = resultatRepository.findById(resultatId)
                .orElseThrow(() -> new BusinessException("Résultat non trouvé"));

        resultat.setEstPublie(true);
        resultat.setDatePublication(LocalDateTime.now());

        resultatRepository.save(resultat);

        return toResponse(resultat);
    }

    public ResultatResponse getByCandidature(Long candidatureId) {
        Resultat resultat = resultatRepository.findByCandidatureId(candidatureId)
                .orElseThrow(() -> new BusinessException("Résultat non trouvé"));

        if (!resultat.getEstPublie()) {
            throw new BusinessException("Les résultats ne sont pas encore publiés");
        }

        return toResponse(resultat);
    }

    private Resultat.Mention determinerMention(double moyenne) {
        if (moyenne >= 10) {
            return Resultat.Mention.ADMIS;
        } else if (moyenne >= 8) {
            return Resultat.Mention.LISTE_ATTENTE;
        } else {
            return Resultat.Mention.REFUSE;
        }
    }

    private ResultatResponse toResponse(Resultat resultat) {
        return new ResultatResponse(
                resultat.getId(),
                resultat.getCandidature().getId(),
                resultat.getCandidature().getCandidat().getNom() + " " + resultat.getCandidature().getCandidat().getPrenom(),
                resultat.getCandidature().getConcours().getTitre(),
                resultat.getMoyenneGenerale(),
                resultat.getMention().name(),
                resultat.getDatePublication(),
                resultat.getEstPublie()
        );
    }
}