package sn.isi.sunuxam.service;

import sn.isi.sunuxam.dto.NoteRequest;
import sn.isi.sunuxam.dto.NoteResponse;
import sn.isi.sunuxam.entity.Candidature;
import sn.isi.sunuxam.entity.Epreuve;
import sn.isi.sunuxam.entity.Note;
import sn.isi.sunuxam.entity.Utilisateur;
import sn.isi.sunuxam.exception.BusinessException;
import sn.isi.sunuxam.repository.CandidatureRepository;
import sn.isi.sunuxam.repository.EpreuveRepository;
import sn.isi.sunuxam.repository.NoteRepository;
import sn.isi.sunuxam.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final CandidatureRepository candidatureRepository;
    private final EpreuveRepository epreuveRepository;
    private final UtilisateurRepository utilisateurRepository;

    public NoteResponse saisirNote(NoteRequest request, String emailAdmin) {
        Candidature candidature = candidatureRepository.findById(request.getCandidatureId())
                .orElseThrow(() -> new BusinessException("Candidature non trouvée"));

        Epreuve epreuve = epreuveRepository.findById(request.getEpreuveId())
                .orElseThrow(() -> new BusinessException("Épreuve non trouvée"));

        Utilisateur admin = utilisateurRepository.findByEmail(emailAdmin)
                .orElseThrow(() -> new BusinessException("Admin non trouvé"));

        Note note = new Note();
        note.setCandidature(candidature);
        note.setEpreuve(epreuve);
        note.setValeurNote(request.getValeurNote());
        note.setDateSaisie(LocalDateTime.now());
        note.setAdminSaisie(admin);

        noteRepository.save(note);

        return toResponse(note);
    }

    public List<NoteResponse> listerParCandidature(Long candidatureId) {
        return noteRepository.findByCandidatureId(candidatureId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private NoteResponse toResponse(Note note) {
        return new NoteResponse(
                note.getId(),
                note.getCandidature().getId(),
                note.getEpreuve().getNomEpreuve(),
                note.getValeurNote(),
                note.getDateSaisie(),
                note.getAdminSaisie().getNom() + " " + note.getAdminSaisie().getPrenom()
        );
    }
}