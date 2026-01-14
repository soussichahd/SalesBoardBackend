package com.example.back.table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "facture")
public class Facture {
    

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long id;
       @Column(name = "numero")
    private String numero;
     @Column(name = "date_creation")
    private LocalDateTime dateCreation;
     @Column(name = "id_commande")
    private Long idCommande;
     @Column(name = "id_createur")
    private Integer idCreateur;
     @Column(name = "totalht")
    private BigDecimal totalHt;
     @Column(name = "totalttc")
    private BigDecimal totalTtc;
     @Column(name = "tva")
    private BigDecimal tva;


     public Facture(){}
     
    
     public Facture(String numero, LocalDateTime dateCreation, Long idCommande, Integer idCreateur, BigDecimal totalHt,
            BigDecimal totalTtc, BigDecimal tva) {
        this.numero = numero;
        this.dateCreation = dateCreation;
        this.idCommande = idCommande;
        this.idCreateur = idCreateur;
        this.totalHt = totalHt;
        this.totalTtc = totalTtc;
        this.tva = tva;
    }


     public void setId(Long id) {
        this.id = id;
    }
     public void setNumero(String numero) {
         this.numero = numero;
     }
     public void setDateCreation(LocalDateTime dateCreation) {
         this.dateCreation = dateCreation;
     }
     public void setIdCommande(Long idCommande) {
         this.idCommande = idCommande;
     }
     public void setIdCreateur(Integer idCreateur) {
         this.idCreateur = idCreateur;
     }
     public void setTotalHt(BigDecimal totalHt) {
         this.totalHt = totalHt;
     }
     public void setTotalTtc(BigDecimal totalTtc) {
         this.totalTtc = totalTtc;
     }
     public void setTva(BigDecimal tva) {
         this.tva = tva;
     }
     public Long getId() {
         return id;
     }
     public String getNumero() {
         return numero;
     }
     public LocalDateTime getDateCreation() {
         return dateCreation;
     }
     public Long getIdCommande() {
         return idCommande;
     }
     public Integer getIdCreateur() {
         return idCreateur;
     }
     public BigDecimal getTotalHt() {
         return totalHt;
     }
     public BigDecimal getTotalTtc() {
         return totalTtc;
     }
     public BigDecimal getTva() {
         return tva;
     }



    
}
