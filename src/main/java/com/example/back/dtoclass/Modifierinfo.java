package com.example.back.dtoclass;

import com.example.back.table.Produits;

public class Modifierinfo {


   private String reference;//la reference de produit qu o n veut modifier
   private Produits produit;
   
   public Modifierinfo(){}
   
   public Modifierinfo(String reference, Produits produit) {
    this.reference = reference;
    this.produit = produit;
}
   public void setReference(String reference) {
    this.reference = reference;
}
   public void setProduit(Produits produit) {
    this.produit = produit;
   }
   public String getReference() {
    return reference;
   }
   public Produits getProduit() {
    return produit;
   }
   



}
