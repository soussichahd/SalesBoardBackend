package com.example.back.table;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "bon_livraison")
public class BonLivraison {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "numero")
    private Integer numero;

    
    @Column(name = "date_livraison")
    private Date dateLivraison;

      @Column(name = "status")
    private String status ;

    @Column(name = "id_commande")
    private Long id_commande;

    @Column(name = "id_createur")
    private Long idCreateur;

 

    @Column(name = "logo")
    private String logo;

    @Column(name = "signature_vendeur")
    private String signatureVendeur;

    @Column(name = "signature_client")
    private String signatureClient;
     public BonLivraison(){}
    public BonLivraison(Integer numero, Date dateLivraison, String status, Long id_commande, Long idCreateur,
         String logo, String signatureVendeur, String signatureClient) {
        this.numero = numero;
        this.dateLivraison = dateLivraison;
        this.status = status;
        this.id_commande = id_commande;
        this.idCreateur = idCreateur;
       
        this.logo = logo;
        this.signatureVendeur = signatureVendeur;
        this.signatureClient = signatureClient;
    }

    public Integer getId() {
        return id;
    }

    public Integer getNumero() {
        return numero;
    }

    public Date getDateLivraison() {
        return dateLivraison;
    }

    public String getStatus() {
        return status;
    }

    public Long getId_commande() {
        return id_commande;
    }

    public Long getIdCreateur() {
        return idCreateur;
    }



    public String getLogo() {
        return logo;
    }

    public String getSignatureVendeur() {
        return signatureVendeur;
    }

    public String getSignatureClient() {
        return signatureClient;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public void setDateLivraison(Date dateLivraison) {
        this.dateLivraison = dateLivraison;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setId_commande(Long id_commande) {
        this.id_commande = id_commande;
    }

    public void setIdCreateur(Long idCreateur) {
        this.idCreateur = idCreateur;
    }

   

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setSignatureVendeur(String signatureVendeur) {
        this.signatureVendeur = signatureVendeur;
    }

    public void setSignatureClient(String signatureClient) {
        this.signatureClient = signatureClient;
    }

    
}
