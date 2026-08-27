package sn.isi.sunuxam.controller;

import sn.isi.sunuxam.dto.ResultatResponse;
import sn.isi.sunuxam.service.ResultatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resultats")
@RequiredArgsConstructor
public class ResultatController {

    private final ResultatService resultatService;

    @PostMapping("/generer/{candidatureId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResultatResponse> genererResultat(@PathVariable Long candidatureId) {
        return ResponseEntity.ok(resultatService.genererResultat(candidatureId));
    }

    @PatchMapping("/{resultatId}/publier")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ResultatResponse> publierResultat(@PathVariable Long resultatId) {
        return ResponseEntity.ok(resultatService.publierResultat(resultatId));
    }

    @GetMapping("/candidature/{candidatureId}")
    public ResponseEntity<ResultatResponse> getByCandidature(@PathVariable Long candidatureId) {
        return ResponseEntity.ok(resultatService.getByCandidature(candidatureId));
    }
}