package com.unchk.back_portail_un_chk.controllers;

import com.unchk.back_portail_un_chk.models.Message;
import com.unchk.back_portail_un_chk.models.Annonce;
import com.unchk.back_portail_un_chk.repositories.MessageRepository;
import com.unchk.back_portail_un_chk.repositories.AnnonceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class CommunicationController {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private AnnonceRepository annonceRepository;

    @GetMapping("/messages")
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    @PostMapping("/messages")
    public ResponseEntity<Message> createMessage(@RequestBody Message message) {
        Message savedMessage = messageRepository.save(message);
        return ResponseEntity.ok(savedMessage);
    }

    @GetMapping("/annonces")
    public List<Annonce> getAllAnnonces() {
        return annonceRepository.findAll();
    }

    @PostMapping("/annonces")
    public ResponseEntity<Annonce> createAnnonce(@RequestBody Annonce annonce) {
        Annonce savedAnnonce = annonceRepository.save(annonce);
        return ResponseEntity.ok(savedAnnonce);
    }
}
