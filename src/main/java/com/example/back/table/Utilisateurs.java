package com.example.back.table;

import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
@Table(name = "utilisateurs")
public class Utilisateurs {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom_utilisateur")
    private String nom;

    @Column(name = "email")
    private String email;

    @Column(name = "mot_de_passe")
    private String pass;

    @Column(name = "telephone")
    private String tel;

    @Column(name = "pays")
    private String pays;

    @Column(name = "societe")
    private String societe;

    @Column(name = "nb_employes")
    private int nb_employes;

    @Column(name = "date_naissance")
    private LocalDate date_naissance;

    @Column(name = "role")
    private String role;
    
     @Column(name = "image_chemin")
    private String imageChemin;
   
    public Utilisateurs() {}

    public Utilisateurs(String nom, String email, String pass, String tel, String pays, String societe, int nb_employes, LocalDate date_naissance,String role,String imageChemin) {
        this.nom = nom;
        this.email = email;
        this.pass = pass;
        this.tel = tel;
        this.pays = pays;
        this.societe = societe;
        this.nb_employes = nb_employes;
        this.date_naissance = date_naissance;
        this.role=role;
        this.imageChemin=imageChemin;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getSociete() {
        return societe;
    }

    public void setSociete(String societe) {
        this.societe = societe;
    }

    public int getNb_employes() {
        return nb_employes;
    }

    public void setNb_employes(int nb_employes) {
        this.nb_employes = nb_employes;
    }

    public LocalDate getDate_naissance() {
        return date_naissance;
    }

    public void setDate_naissance(LocalDate date_naissance) {
        this.date_naissance = date_naissance;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setImageChemin(String imageChemin) {
        this.imageChemin = imageChemin;
    }

    public String getImageChemin() {
        return imageChemin;
    }
   
}
