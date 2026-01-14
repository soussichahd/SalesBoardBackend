package com.example.back.table;

import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
@Table(name = "notification_detail")
public class Detail_Notification {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

     @Column(name = "id_produit")
    private Long idProduit;

     @Column(name = "id_notification")
    private Long idNotification;


     @Column(name = "valeur_ajouter")
    private float valeur_ajouter;
    
    public Detail_Notification(){}
    
     public Detail_Notification(Long idProduit, Long idNotification, float valeur_ajouter) {
        this.idProduit = idProduit;
        this.idNotification = idNotification;
        this.valeur_ajouter = valeur_ajouter;
    }

     public Long getId() {
        return id;
    }


     public Long getIdProduit() {
         return idProduit;
     }


     public Long getIdNotification() {
         return idNotification;
     }


     public float getValeur_ajouter() {
         return valeur_ajouter;
     }


     public void setId(Long id) {
         this.id = id;
     }


     public void setIdProduit(Long idProduit) {
         this.idProduit = idProduit;
     }


     public void setIdNotification(Long idNotification) {
         this.idNotification = idNotification;
     }


     public void setValeur_ajouter(float valeur_ajouter) {
         this.valeur_ajouter = valeur_ajouter;
     }


    
}
