package com.abernathyclinic.medilabo.controller;

import com.abernathyclinic.medilabo.domain.Note;
import com.abernathyclinic.medilabo.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:8082")
@RestController
@RequestMapping("/api/notes")
public class NotesController {

    @Autowired
    private NoteService noteService;

    @GetMapping("/{patientId}")
    public List<Note> getNotes(@PathVariable Long patientId) {
        return noteService.getNotesByPatientId(patientId);
    }

    @PostMapping
    public Note addNote(@RequestBody Note note) {
        return noteService.saveNote(note);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
    }
}
