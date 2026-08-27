package sn.isi.sunuxam.controller;

import sn.isi.sunuxam.dto.NoteRequest;
import sn.isi.sunuxam.dto.NoteResponse;
import sn.isi.sunuxam.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<NoteResponse> saisirNote(
            @Valid @RequestBody NoteRequest request,
            Authentication authentication
    ) {
        String emailAdmin = authentication.getName();
        return ResponseEntity.ok(noteService.saisirNote(request, emailAdmin));
    }

    @GetMapping("/candidature/{candidatureId}")
    public ResponseEntity<List<NoteResponse>> listerParCandidature(@PathVariable Long candidatureId) {
        return ResponseEntity.ok(noteService.listerParCandidature(candidatureId));
    }
}