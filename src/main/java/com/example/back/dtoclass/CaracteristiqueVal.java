package com.example.back.dtoclass;

public class CaracteristiqueVal {
    private String nomCaracteristique;
    private float valeur;
    private Long idValeur;
     private Long idCar;

    
    public CaracteristiqueVal(){}
    public CaracteristiqueVal(String nomCaracteristique, float valeur,Long idval,Long idcar) {
        this.nomCaracteristique = nomCaracteristique;
        this.valeur = valeur;
        this.idValeur=idval;
        this.idCar=idcar;
    }
    
    public Long getIdCar() {
        return idCar;
    }
    public void setIdCar(Long idCar) {
        this.idCar = idCar;
    }
    public void setIdValeur(Long idValeur) {
        this.idValeur = idValeur;
    }
    public Long getIdValeur() {
        return idValeur;
    }
    public String getnomCaracteristique() {
        return nomCaracteristique;
    }
    public float getValeur() {
        return valeur;
    }
    public void setnomCaracteristique(String nomCaracteristique) {
        this.nomCaracteristique = nomCaracteristique;
    }
    public void setValeur(float valeur) {
        this.valeur = valeur;
    }
    public void setNomCaracteristique(String nomCaracteristique) {
        this.nomCaracteristique = nomCaracteristique;
    }
    

}
