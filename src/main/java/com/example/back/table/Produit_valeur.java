package com.example.back.table;

import jakarta.persistence.*;


@Entity
@Table(name="produit_valeur")
public class Produit_valeur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "id")
    private Long id;

    @Column(name = "id_Produit", nullable = false)
    private Long idProduit;

    @Column(name = "id_valeur_caracteristique", nullable = false)
    private Long IdValeur;
    public Produit_valeur(){

    }
    public Produit_valeur( Long idProduit, Long IdValeur) {
        
        this.idProduit = idProduit;
        this.IdValeur = IdValeur;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setidProduit(Long idProduit) {
        this.idProduit = idProduit;
    }

    public void setIdValeur(Long IdValeur) {
        this.IdValeur = IdValeur;
    }

    public Long getId() {
        return id;
    }

    public Long getidProduit() {
        return idProduit;
    }

    public Long getIdValeur() {
        return this.IdValeur;
    }
}
