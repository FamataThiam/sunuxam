package sn.isi.sunuxam.controller;

import sn.isi.sunuxam.dto.ConcoursRequest;
import sn.isi.sunuxam.dto.ConcoursResponse;
import sn.isi.sunuxam.service.ConcoursService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/concours")
@RequiredArgsConstructor
public class ConcoursController {

    private final ConcoursService concoursService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ConcoursResponse> creer(
            @Valid @RequestBody ConcoursRequest request,
            Authentication authentication
    ) {
        String emailAdmin = authentication.getName();
        return ResponseEntity.ok(concoursService.creerConcours(request, emailAdmin));
    }

    @GetMapping
    public ResponseEntity<List<ConcoursResponse>> listerTous() {
        return ResponseEntity.ok(concoursService.listerTous());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConcoursResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(concoursService.getById(id));
    }
}