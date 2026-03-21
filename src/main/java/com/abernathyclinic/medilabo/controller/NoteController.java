package com.abernathyclinic.medilabo.controller;

import com.abernathyclinic.medilabo.domain.Note;
import com.abernathyclinic.medilabo.service.NoteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    // Add note
    @PostMapping
    public Note addNote(@RequestBody Note note) {
        return noteService.addNote(note);
    }

    // Get notes by patient
    @GetMapping("/patient/{patientId}")
    public List<Note> getNotes(@PathVariable Long patientId) {
        return noteService.getNotesByPatientId(patientId);
    }

    // Edit / Update note
    @PutMapping("/{id}")
    public Note updateNote(@PathVariable Long id, @RequestBody Note note) {
        return noteService.updateNote(id, note);
    }

    // Delete note
    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
    }
}
