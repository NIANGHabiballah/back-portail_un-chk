package com.unchk.back_portail_un_chk.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/enseignant")
@CrossOrigin(origins = "http://localhost:4200")
public class EnseignantController {

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalEtudiants", 45);
        stats.put("moyenneClasse", 14.2);
        stats.put("tauxReussite", 87);
        stats.put("devoirsEnAttente", 12);
        
        return ResponseEntity.ok(stats);
    }
}
