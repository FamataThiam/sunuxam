package sn.isi.sunuxam.repository;

import sn.isi.sunuxam.entity.PieceJustificative;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PieceJustificativeRepository extends JpaRepository<PieceJustificative, Long> {

    List<PieceJustificative> findByCandidatureId(Long candidatureId);
}