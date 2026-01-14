package com.example.back.dtoclass;

import java.util.List;

import com.example.back.table.Produits;
//cette class est utiliser pour l enregistrement d un produit car on a besion de tableau des id des valeur_caracteristique 
public class EnregistrerProduit {
    private Produits prod;
    private List<Long> tabValue;
    public EnregistrerProduit(){

    }
    public EnregistrerProduit(Produits prod, List<Long> tabValue) {
        this.prod = prod;
        this.tabValue = tabValue;
    }
    public void setProd(Produits prod) {
        this.prod = prod;
    }
    public void setTabValue(List<Long> tabValue) {
        this.tabValue = tabValue;
    }
    public Produits getProd() {
        return prod;
    }
    public List<Long> getTabValue() {
        return tabValue;
    }

}
