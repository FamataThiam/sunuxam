package sn.isi.sunuxam.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "candidatures")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Candidature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_candidat", nullable = false)
    private Utilisateur candidat;

    @ManyToOne
    @JoinColumn(name = "id_concours", nullable = false)
    private Concours concours;

    private LocalDateTime dateSoumission;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutCandidature statut;

    private LocalDateTime dateMajStatut;

    public enum StatutCandidature {
        EN_ATTENTE, DOSSIER_COMPLET, ADMIS, REFUSE, EN_ATTENTE_DELIBERATION
    }
}