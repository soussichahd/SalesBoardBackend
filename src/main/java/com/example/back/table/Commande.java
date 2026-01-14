package com.example.back.table;

import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
@Table(name = "commande")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

     @Column(name = "etat")
    private String etat;

     @Column(name = "montant_total")
   private Float montant_totale;

    @Column(name = "date_creation")
   private LocalDate date_creation;

    @Column(name = "id_client")
   private Long idClient;

    @Column(name = "id_vendeur")
   private Long idVendeur;

    @Column(name = "id_magasinier")
    private Long idMagasinier;
    

    public Commande(){}

    
    public Commande(String etat, Float montant_totale, LocalDate date_creation, Long idClient, Long idVendeur,
            Long idMagasinier) {
        this.etat = etat;
        this.montant_totale = montant_totale;
        this.date_creation = date_creation;
        this.idClient = idClient;
        this.idVendeur = idVendeur;
        this.idMagasinier = idMagasinier;
    }


    public Long getId() {
        return id;
    }


    public Float getMontant_totale() {
        return montant_totale;
    }


    public LocalDate getDate_creation() {
        return date_creation;
    }


    public Long getIdClient() {
        return idClient;
    }


    public Long getidVendeur() {
        return idVendeur;
    }


    public Long getidMagasinier() {
        return idMagasinier;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public void setMontant_totale(Float montant_totale) {
        this.montant_totale = montant_totale;
    }


    public void setDate_creation(LocalDate date_creation) {
        this.date_creation = date_creation;
    }


    public void setIdClient(Long idClient) {
        this.idClient = idClient;
    }


    public void setidVendeur(Long idVendeur) {
        this.idVendeur = idVendeur;
    }


    public void setidMagasinier(Long idMagasinier) {
        this.idMagasinier = idMagasinier;
    }





    public void setEtat(String etat) {
        this.etat = etat;
    }





    public String getEtat() {
        return etat;
    }
     










}
