package sn.isi.sunuxam.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "notes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_candidature", nullable = false)
    private Candidature candidature;

    @ManyToOne
    @JoinColumn(name = "id_epreuve", nullable = false)
    private Epreuve epreuve;

    @Column(nullable = false)
    private Double valeurNote;

    private LocalDateTime dateSaisie;

    @ManyToOne
    @JoinColumn(name = "id_admin_saisie", nullable = false)
    private Utilisateur adminSaisie;
}