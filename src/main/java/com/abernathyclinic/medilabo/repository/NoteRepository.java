package com.abernathyclinic.medilabo.repository;

import com.abernathyclinic.medilabo.domain.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByPatientId(Long patientId);

}
