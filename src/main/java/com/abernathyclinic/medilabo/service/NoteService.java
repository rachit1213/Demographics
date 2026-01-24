package com.abernathyclinic.medilabo.service;

import com.abernathyclinic.medilabo.domain.Note;
import com.abernathyclinic.medilabo.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    public List<Note> getNotesByPatientId(Long patientId) {
        return noteRepository.findByPatientId(patientId);
    }

    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }

    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }
}
