package com.example.back.dtoclass;

import java.util.List;
import java.util.Map;

import com.example.back.table.Categorie;
import com.example.back.table.Produits;
import com.example.back.table.Valeur_caracteristique;
import com.example.back.table.Caracteristique;

public class InfoProduitdetail {
    private Long id;
    private String designation;
    private String description;
    private String reference;
    private String imageChemin;
    private float prixHt;
    private float prixTtc;
    private float quantitestock;
  
    private Categorie nomCategorie;
    private List<CaracteristiqueVal>caracteristiques;
    public InfoProduitdetail(){}
   

    public InfoProduitdetail(Long id,String designation, String description, String reference, String imageChemin,
            float prixHt, float prixTtc, int quantitestock, Categorie nomCategorie,
            List<CaracteristiqueVal> caracteristiques) {
        this.designation = designation;
        this.description = description;
        this.reference = reference;
        this.imageChemin = imageChemin;
        this.prixHt = prixHt;
        this.prixTtc = prixTtc;
        this.quantitestock = quantitestock;
        this.nomCategorie = nomCategorie;
        this.caracteristiques = caracteristiques;
        this.id=id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public void setDesignation(String designation) {
        this.designation = designation;
    }


    public void setDescription(String description) {
        this.description = description;
    }


    public void setReference(String reference) {
        this.reference = reference;
    }


    public void setImageChemin(String imageChemin) {
        this.imageChemin = imageChemin;
    }


    public void setPrixHt(float prixHt) {
        this.prixHt = prixHt;
    }


    public void setPrixTtc(float prixTtc) {
        this.prixTtc = prixTtc;
    }


    public void setQuantitestock(float quantitestock) {
        this.quantitestock = quantitestock;
    }


    public void setNomCategorie(Categorie nomCategorie) {
        this.nomCategorie = nomCategorie;
    }


    public void setCaracteristiques(List<CaracteristiqueVal> caracteristiques) {
        this.caracteristiques = caracteristiques;
    }


    public Long getId() {
        return id;
    }


    public String getDesignation() {
        return designation;
    }


    public String getDescription() {
        return description;
    }


    public String getReference() {
        return reference;
    }


    public String getImageChemin() {
        return imageChemin;
    }


    public float getPrixHt() {
        return prixHt;
    }


    public float getPrixTtc() {
        return prixTtc;
    }


    public float getQuantitestock() {
        return quantitestock;
    }


    public Categorie getNomCategorie() {
        return nomCategorie;
    }


    public List<CaracteristiqueVal> getCaracteristiques() {
        return caracteristiques;
    }


  
    
   


}