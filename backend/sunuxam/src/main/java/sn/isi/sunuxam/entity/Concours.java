package sn.isi.sunuxam.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "concours")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Concours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDateTime dateDebutInscription;

    private LocalDateTime dateLimiteInscription;

    private LocalDateTime dateDeliberation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutConcours statut;

    @ManyToOne
    @JoinColumn(name = "id_admin_createur", nullable = false)
    private Utilisateur adminCreateur;

    public enum StatutConcours {
        OUVERT, FERME, RESULTATS_PUBLIES
    }
}