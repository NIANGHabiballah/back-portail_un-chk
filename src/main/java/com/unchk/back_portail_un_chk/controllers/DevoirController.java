package com.unchk.back_portail_un_chk.controllers;

import com.unchk.back_portail_un_chk.models.Devoir;
import com.unchk.back_portail_un_chk.repositories.DevoirRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/devoirs")
@CrossOrigin(origins = "http://localhost:4200")
public class DevoirController {

    private static final String UPLOAD_DIR = "uploads/devoirs/";
    
    @Autowired
    private DevoirRepository devoirRepository;

    @GetMapping("/etudiant/{etudiantId}")
    public ResponseEntity<List<Devoir>> getDevoirsByEtudiant(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(devoirRepository.findByEtudiantId(etudiantId));
    }

    @PostMapping("/submit")
    public ResponseEntity<?> submitDevoir(
            @RequestParam("file") MultipartFile file,
            @RequestParam("devoirId") String devoirId) {
        
        try {
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            String fileName = devoirId + "_" + System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR + fileName);
            Files.write(filePath, file.getBytes());

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Devoir soumis avec succès");
            response.put("fileName", fileName);

            return ResponseEntity.ok(response);
        } catch (IOException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "Erreur lors de la soumission: " + e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }
}
