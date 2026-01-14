package com.example.back.table;

import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
@Table(name="mouvement")
public class Mouvement {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_mouvement")
    private LocalDate dateMouvement; // ou LocalDateTime pour un format date

    @Column(name = "quantite")
    private int quantite;
    @Column(name = "type_mouvement")
    private String typeMouvement; // "entrer" ou "sortie"

    @Column(name = "id_utilisateur")
    private Long idUtilisateur;

    @Column(name = "id_produit")
    private Long idProduit;

    public Mouvement() {
    }

    public Mouvement( LocalDate dateMouvement, int quantite, String typeMouvement, Long idUtilisateur, Long idProduit) {
       
        this.dateMouvement = dateMouvement;
        this.quantite = quantite;
        this.typeMouvement = typeMouvement;
        this.idUtilisateur = idUtilisateur;
        this.idProduit = idProduit;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDateMouvement() {
        return dateMouvement;
    }

    public void setDateMouvement(LocalDate dateMouvement) {
        this.dateMouvement = dateMouvement;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public String getTypeMouvement() {
        return typeMouvement;
    }

    public void setTypeMouvement(String typeMouvement) {
        this.typeMouvement = typeMouvement;
    }

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public Long getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(Long idProduit) {
        this.idProduit = idProduit;
    }

    
}
