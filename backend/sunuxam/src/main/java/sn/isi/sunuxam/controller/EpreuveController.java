package sn.isi.sunuxam.controller;

import sn.isi.sunuxam.dto.EpreuveRequest;
import sn.isi.sunuxam.dto.EpreuveResponse;
import sn.isi.sunuxam.service.EpreuveService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/epreuves")
@RequiredArgsConstructor
public class EpreuveController {

    private final EpreuveService epreuveService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EpreuveResponse> creer(@Valid @RequestBody EpreuveRequest request) {
        return ResponseEntity.ok(epreuveService.creerEpreuve(request));
    }

    @GetMapping("/concours/{concoursId}")
    public ResponseEntity<List<EpreuveResponse>> listerParConcours(@PathVariable Long concoursId) {
        return ResponseEntity.ok(epreuveService.listerParConcours(concoursId));
    }
}