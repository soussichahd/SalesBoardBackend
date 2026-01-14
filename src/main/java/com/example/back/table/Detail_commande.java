package com.example.back.table;

import jakarta.persistence.*;


@Entity
@Table(name = "detail_commande")
public class Detail_commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    
   @Column(name = "id_produit")
   private Long idProduit;


    @Column(name = "id_commande")
   private Long idCommande;

   @Column(name = "quantite")
   private float  quantite;
   

   public Detail_commande(){}

   public Detail_commande(Long id_produit, Long idCommande, float quantite) {
    this.idProduit = id_produit;
    this.idCommande = idCommande;
    this.quantite = quantite;
}

   public void setId(Long id) {
    this.id = id;
   }

   public void setIdProduit(Long idProduit) {
    this.idProduit = idProduit;
   }

   public void setIdCommande(Long idCommande) {
    this.idCommande = idCommande;
   }

   public void setQuantite(float quantite) {
    this.quantite = quantite;
   }

   public Long getId() {
    return id;
   }

   public Long getIdProduit() {
    return idProduit;
   }

   public Long getIdCommande() {
    return idCommande;
   }

   public float getQuantite() {
    return quantite;
   }

    
}
