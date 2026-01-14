package com.example.back.dtoclass;

import java.time.LocalDate;
import java.util.List;

import com.example.back.table.*;


public class CommandeDTO {

    private Long id;
    private LocalDate date_creation;
    private String etat;
    private int nbproduit;
    private float montant_totale;
    private Client client;
    private List<Produits> listeProduit;
    private List<Detail_commande> detailliste; // Tu l'avais oublié dans le constructeur + getters/setters
     private Utilisateurs vendeur;
       private Utilisateurs magasinier;
    public CommandeDTO() {
    }

    public CommandeDTO(Long id, LocalDate date_creation, String etat, int nbproduit,
                       float montant_totale, Client client, List<Produits> listeProduit,
                       List<Detail_commande> detailliste,Utilisateurs v,Utilisateurs m) {
        this.id = id;
        this.date_creation = date_creation;
        this.etat = etat;
        this.nbproduit = nbproduit;
        this.montant_totale = montant_totale;
        this.client = client;
        this.listeProduit = listeProduit;
        this.detailliste = detailliste;
        this.vendeur=v;
        this.magasinier=m;
    }

    // Getters et Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate_creation() {
        return date_creation;
    }

    public void setDate_creation(LocalDate date_creation) {
        this.date_creation = date_creation;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public int getNbproduit() {
        return nbproduit;
    }

    public void setNbproduit(int nbproduit) {
        this.nbproduit = nbproduit;
    }

    public float getMontant_totale() {
        return montant_totale;
    }

    public void setMontant_totale(float montant_totale) {
        this.montant_totale = montant_totale;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<Produits> getListeProduit() {
        return listeProduit;
    }

    public void setListeProduit(List<Produits> listeProduit) {
        this.listeProduit = listeProduit;
    }

    public List<Detail_commande> getDetailliste() {
        return detailliste;
    }

    public void setDetailliste(List<Detail_commande> detailliste) {
        this.detailliste = detailliste;
    }

    public void setVendeur(Utilisateurs vendeur) {
        this.vendeur = vendeur;
    }

    public Utilisateurs getVendeur() {
        return vendeur;
    }

    public void setMagasinier(Utilisateurs magasinier) {
        this.magasinier = magasinier;
    }

    public Utilisateurs getMagasinier() {
        return magasinier;
    }
}
