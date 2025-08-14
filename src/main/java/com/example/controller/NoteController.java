package com.example.controller;

import com.example.model.Note;
import com.example.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    private NoteRepository noteRepository;

    @PostMapping
    public Note create(@RequestBody Note note){
        return noteRepository.save(note);
    }

    @GetMapping
    public List<Note> getAll(){
        return noteRepository.findAll();
    }

    @GetMapping("/{id}")
    public Note getById(@PathVariable Long id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id " + id));
    }


    @PutMapping("/{id}")
    public Note update(@PathVariable Long id, @RequestBody Note noteDetails) {
        Note note = noteRepository.findById(id).orElseThrow();
        note.setTitle(noteDetails.getTitle());
        note.setContent(noteDetails.getContent());
        return noteRepository.save(note);
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        noteRepository.deleteById(id);
        return "Note Deleted";
    }
    @DeleteMapping
    public String delete(){
        noteRepository.deleteAll();
        return "All notes Deleted";
    }
}
