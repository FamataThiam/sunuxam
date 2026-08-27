package sn.isi.sunuxam.repository;

import sn.isi.sunuxam.entity.Concours;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConcoursRepository extends JpaRepository<Concours, Long> {

    List<Concours> findByStatut(Concours.StatutConcours statut);
}