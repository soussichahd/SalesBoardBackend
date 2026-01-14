package com.example.back.table;

import jakarta.persistence.*;


@Entity
@Table(name = "valeur_caracteristique")
public class Valeur_caracteristique {
      @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

       @Column(name = "valeur")
    private float valeur; 

   
    @ManyToOne
    @JoinColumn(name = "id_caracteristique")
    private Caracteristique caracteristique;

    public Valeur_caracteristique(){

    }
    public Valeur_caracteristique(Long id, float valeur, Caracteristique caracteristique) {
        this.id = id;
        this.valeur = valeur;
        this.caracteristique = caracteristique;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setValeur(float valeur) {
        this.valeur = valeur;
    }

    public void setCaracteristique(Caracteristique caracteristique) {
        this.caracteristique = caracteristique;
    }

    public Long getId() {
        return id;
    }

    public float getValeur() {
        return valeur;
    }

    public Caracteristique getCaracteristique() {
        return caracteristique;
    }

    

}
