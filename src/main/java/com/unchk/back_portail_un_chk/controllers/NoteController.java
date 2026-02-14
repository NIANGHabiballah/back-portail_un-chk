package com.unchk.back_portail_un_chk.controllers;

import com.unchk.back_portail_un_chk.models.Note;
import com.unchk.back_portail_un_chk.repositories.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "http://localhost:4200")
public class NoteController {

    @Autowired
    private NoteRepository noteRepository;

    @GetMapping("/etudiant/{etudiantId}")
    public ResponseEntity<List<Note>> getNotesByEtudiant(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(noteRepository.findByEtudiantId(etudiantId));
    }

    @PostMapping("/batch")
    public ResponseEntity<?> createNotesBatch(@RequestBody List<Note> notes) {
        List<Note> savedNotes = noteRepository.saveAll(notes);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", notes.size() + " notes enregistrées");
        response.put("data", savedNotes);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/batch")
    public ResponseEntity<?> updateNotesBatch(@RequestBody List<Note> notes) {
        List<Note> updatedNotes = noteRepository.saveAll(notes);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", notes.size() + " notes mises à jour");
        response.put("data", updatedNotes);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/moyenne/{etudiantId}")
    public ResponseEntity<?> getMoyenne(@PathVariable Long etudiantId) {
        List<Note> notes = noteRepository.findByEtudiantId(etudiantId);
        double somme = 0;
        int totalCoef = 0;
        
        for (Note note : notes) {
            somme += note.getNote() * note.getCoefficient();
            totalCoef += note.getCoefficient();
        }
        
        double moyenne = totalCoef > 0 ? somme / totalCoef : 0;
        
        Map<String, Object> response = new HashMap<>();
        response.put("moyenne", Math.round(moyenne * 10.0) / 10.0);
        response.put("totalNotes", notes.size());
        return ResponseEntity.ok(response);
    }
}
