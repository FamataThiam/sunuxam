package sn.isi.sunuxam.repository;

import sn.isi.sunuxam.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByCandidatureId(Long candidatureId);
}