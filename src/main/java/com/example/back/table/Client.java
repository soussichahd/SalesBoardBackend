package com.example.back.table;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity //elle vas transformer la class a une table jpa 
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "civilite")
    private String civilite;
    @Column(name = "adresse")
    private String adresse;

    @Column(name = "telephone")

    private String telephone;

    @Column(name = "email")
    private String email;


    @Column(name = "pays")
    private String pays;

    @Column(name = "fax")
    private String fax;
     
    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(name = "description")
    private String description;

 @Column(name = "image_chemin")
    private String imageChemin;


    public Client() {
    }
   

    public Client(String nom, String civilite, String adresse, String telephone, String email,
                   String pays, String fax, LocalDate dateNaissance, String description,String image) {
        this.nom = nom;
        this.civilite = civilite;
        this.adresse = adresse;
        this.telephone = telephone;
        this.email = email;
        
        this.pays = pays;
        this.fax = fax;
        this.dateNaissance = dateNaissance;
        this.description = description;
        this.imageChemin=image;
    }

    // ----- Getters & Setters -----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getCivilite() {
        return civilite;
    }

    public void setCivilite(String civilite) {
        this.civilite = civilite;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

   

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public String getImageChemin() {
        return imageChemin;
    }


    public void setImageChemin(String imageChemin) {
        this.imageChemin = imageChemin;
    }
}
