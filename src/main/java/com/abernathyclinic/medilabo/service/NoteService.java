package com.abernathyclinic.medilabo.service;

import com.abernathyclinic.medilabo.domain.Note;
import com.abernathyclinic.medilabo.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // ================= ADD NOTE =================

    public Note addNote(Note note) {

        if (note.getPatientId() == null) {
            throw new RuntimeException("Patient ID is required");
        }

        if (note.getComment() == null || note.getComment().trim().isEmpty()) {
            throw new RuntimeException("Comment cannot be empty");
        }

        return noteRepository.save(note);
    }

    // ================= GET NOTES =================

    public List<Note> getNotesByPatientId(Long patientId) {

        // If you updated repository to OrderByIdDesc → use that here
        return noteRepository.findByPatientId(patientId);
    }

    // ================= UPDATE NOTE =================

    public Note updateNote(Long id, Note note) {

        return noteRepository.findById(id)
                .map(existing -> {

                    if (note.getComment() != null && !note.getComment().trim().isEmpty()) {
                        existing.setComment(note.getComment());
                    }

                    return noteRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Note not found with id: " + id));
    }

    // ================= DELETE NOTE =================

    public void deleteNote(Long id) {

        if (!noteRepository.existsById(id)) {
            throw new RuntimeException("Note not found with id: " + id);
        }

        noteRepository.deleteById(id);
    }
}
