package com.example.back.dtoclass;
//une classe utiliser pour modifier le stock
public class mvt {
   private Long id_prod;//id de produit a modifier
   private Long  quantite;//la quantite entrer ou sortie
   private String mouvement;//le type de mvt entree/sortie

    public mvt(){}
   public mvt(Long id_prod, Long quantite, String mouvement) {
    this.id_prod = id_prod;
    this.quantite = quantite;
    this.mouvement = mouvement;
}
   public void setId_prod(Long id_prod) {
    this.id_prod = id_prod;
}
   public void setQuantite(Long quantite) {
    this.quantite = quantite;
   }
   public void setMouvement(String mouvement) {
    this.mouvement = mouvement;
   }
   public Long getId_prod() {
    return id_prod;
   }
   public Long getQuantite() {
    return quantite;
   }
   public String getMouvement() {
    return mouvement;
   }




   
}
