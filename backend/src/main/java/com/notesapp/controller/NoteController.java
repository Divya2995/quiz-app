package com.notesapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.notesapp.entity.Note;
import com.notesapp.repository.NoteRepository;

@RestController
@RequestMapping("/notes")
@CrossOrigin(origins = "*", allowCredentials = "false")
public class NoteController {       

    @Autowired
    private NoteRepository noteRepository;

    @PostMapping
    public Note createNote(@RequestBody Note note) {
        return noteRepository.save(note);
    }

    @GetMapping
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    @PutMapping("/{id}")
    public Note updateNote(@PathVariable Long id, @RequestBody Note updatedNote) {
        Optional<Note> optionalNote = noteRepository.findById(id);

        if (optionalNote.isPresent()) {
            Note note = optionalNote.get();
            note.setTitle(updatedNote.getTitle());
            note.setDescription(updatedNote.getDescription());
            return noteRepository.save(note);
        } else {
            throw new RuntimeException("Note with id " + id + " not found");
        }
    }

    @DeleteMapping("/{id}")
    public String deleteNote(@PathVariable Long id) {
        if (noteRepository.existsById(id)) {
            noteRepository.deleteById(id);
            return "Note deleted successfully";
        } else {
            return "Note with id " + id + " not found";
        }
    }
}