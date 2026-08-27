package sn.isi.sunuxam.repository;

import sn.isi.sunuxam.entity.Resultat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResultatRepository extends JpaRepository<Resultat, Long> {

    Optional<Resultat> findByCandidatureId(Long candidatureId);
}