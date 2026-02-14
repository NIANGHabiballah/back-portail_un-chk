package com.unchk.back_portail_un_chk.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "devoirs")
public class Devoir {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String titre;
    private String matiere;
    private String description;
    private String dateLimite;
    private String statut;
    private String fichierPath;
    private Long etudiantId;
    private LocalDateTime dateSubmission;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    
    public String getMatiere() { return matiere; }
    public void setMatiere(String matiere) { this.matiere = matiere; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getDateLimite() { return dateLimite; }
    public void setDateLimite(String dateLimite) { this.dateLimite = dateLimite; }
    
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    
    public String getFichierPath() { return fichierPath; }
    public void setFichierPath(String fichierPath) { this.fichierPath = fichierPath; }
    
    public Long getEtudiantId() { return etudiantId; }
    public void setEtudiantId(Long etudiantId) { this.etudiantId = etudiantId; }
    
    public LocalDateTime getDateSubmission() { return dateSubmission; }
    public void setDateSubmission(LocalDateTime dateSubmission) { this.dateSubmission = dateSubmission; }
}
