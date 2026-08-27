package sn.isi.sunuxam.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "resultats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Resultat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "id_candidature", nullable = false, unique = true)
    private Candidature candidature;

    private Double moyenneGenerale;

    @Enumerated(EnumType.STRING)
    private Mention mention;

    private LocalDateTime datePublication;

    @Column(nullable = false)
    private Boolean estPublie = false;

    public enum Mention {
        ADMIS, LISTE_ATTENTE, REFUSE
    }
}