package com.example.back.dtoclass;

public class Modifierstock {
   private Long idprod;//l id de produit qu on veut modifier son stock
   private Long idUser;//l utilisateur qui modifie le stock(magasignier)
    
   private int quantite;
   private String type;//type de mouvement 
 public void Modifierstock(){}
   
   public Modifierstock(Long idprod, Long idUser, int quantite, String type) {
    this.idprod = idprod;
    this.idUser = idUser;
    this.quantite = quantite;
    this.type = type;
}

   public Long getIdprod() {
    return idprod;
}
   public Long getIdUser() {
    return idUser;
   }
   public int getQuantite() {
    return quantite;
   }
   public String getType() {
    return type;
   }
   public void setIdprod(Long idprod) {
    this.idprod = idprod;
   }
   public void setIdUser(Long idUser) {
    this.idUser = idUser;
   }
   public void setQuantite(int quantite) {
    this.quantite = quantite;
   }
   public void setType(String type) {
    this.type = type;
   }


   
}
