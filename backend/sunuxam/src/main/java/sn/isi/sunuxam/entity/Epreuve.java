package sn.isi.sunuxam.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "epreuves")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Epreuve {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomEpreuve;

    @Column(nullable = false)
    private Double coefficient;

    @Column(nullable = false)
    private Integer duree;

    @ManyToOne
    @JoinColumn(name = "id_concours", nullable = false)
    private Concours concours;
}