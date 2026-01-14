
package com.example.back.table;

import java.time.LocalDateTime;

import jakarta.persistence.*;


@Entity
@Table(name = "notification")
public class Notification{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_creation")
    private LocalDateTime date_creation;

  @Column(name = "etat")
    private String etat;
   
     @Column(name = "id_admin")
    private Long idAdmin;
    
     @Column(name = "id_commande")
    private Long idCommande;
    
 public Notification(){

 }
 

     public Notification(LocalDateTime date_creation, String etat, Long idCommande, Long idAdmin) {
    this.date_creation = date_creation;
    this.etat = etat;
    this.idAdmin = idAdmin;
    this.idCommande=idCommande;
}


     public Long getId() {
        return id;
    }

     public LocalDateTime getDate_creation() {
         return date_creation;
     }

     public String getEtat() {
         return etat;
     }

     public Long getIdAdmin() {
         return idAdmin;
     }

     public void setId(Long id) {
         this.id = id;
     }

     public void setDate_creation(LocalDateTime date_creation) {
         this.date_creation = date_creation;
     }

     public void setEtat(String etat) {
         this.etat = etat;
     }

     public void setIdAdmin(Long idAdmin) {
         this.idAdmin = idAdmin;
     }


     public void setIdCommande(Long idCommande) {
         this.idCommande = idCommande;
     }


     public Long getIdCommande() {
         return idCommande;
     }
    
}