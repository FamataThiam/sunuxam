package sn.isi.sunuxam.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "pieces_justificatives")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PieceJustificative {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_candidature", nullable = false)
    private Candidature candidature;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypePiece typePiece;

    @Column(nullable = false)
    private String urlFichier;

    private LocalDateTime dateUpload;

    public enum TypePiece {
        CV, PHOTO, DIPLOME, AUTRE
    }
}