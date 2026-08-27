package sn.isi.sunuxam.controller;

import sn.isi.sunuxam.dto.CandidatureRequest;
import sn.isi.sunuxam.dto.CandidatureResponse;
import sn.isi.sunuxam.dto.ChangerStatutRequest;
import sn.isi.sunuxam.service.CandidatureService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidatures")
@RequiredArgsConstructor
public class CandidatureController {

    private final CandidatureService candidatureService;

    @PostMapping
    public ResponseEntity<CandidatureResponse> postuler(
            @Valid @RequestBody CandidatureRequest request,
            Authentication authentication
    ) {
        String emailCandidat = authentication.getName();
        return ResponseEntity.ok(candidatureService.postuler(request, emailCandidat));
    }

    @GetMapping("/mes-candidatures")
    public ResponseEntity<List<CandidatureResponse>> mesCandidatures(Authentication authentication) {
        String emailCandidat = authentication.getName();
        return ResponseEntity.ok(candidatureService.mesCandidatures(emailCandidat));
    }

    @GetMapping("/concours/{concoursId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<CandidatureResponse>> listerParConcours(@PathVariable Long concoursId) {
        return ResponseEntity.ok(candidatureService.listerParConcours(concoursId));
    }

    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CandidatureResponse> changerStatut(
            @PathVariable Long id,
            @Valid @RequestBody ChangerStatutRequest request
    ) {
        return ResponseEntity.ok(candidatureService.changerStatut(id, request.getStatut()));
    }
}