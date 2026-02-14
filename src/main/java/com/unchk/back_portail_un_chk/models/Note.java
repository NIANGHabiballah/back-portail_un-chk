package com.unchk.back_portail_un_chk.models;

import jakarta.persistence.*;

@Entity
@Table(name = "notes")
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long etudiantId;
    private String matiere;
    private String enseignant;
    private Double note;
    private Integer coefficient;
    private String statut;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getEtudiantId() { return etudiantId; }
    public void setEtudiantId(Long etudiantId) { this.etudiantId = etudiantId; }
    
    public String getMatiere() { return matiere; }
    public void setMatiere(String matiere) { this.matiere = matiere; }
    
    public String getEnseignant() { return enseignant; }
    public void setEnseignant(String enseignant) { this.enseignant = enseignant; }
    
    public Double getNote() { return note; }
    public void setNote(Double note) { this.note = note; }
    
    public Integer getCoefficient() { return coefficient; }
    public void setCoefficient(Integer coefficient) { this.coefficient = coefficient; }
    
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}
