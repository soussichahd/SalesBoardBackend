package com.example.back.dtoclass;

import com.example.back.table.*;

public class BonLivraisonDTO {
    private BonLivraison bon;
     private Client client;
    private Utilisateurs magasinier;
    private void BonLivraison(){}
    
    public BonLivraisonDTO(com.example.back.table.BonLivraison bon, Client client, Utilisateurs magasinier) {
        this.bon = bon;
        this.client = client;
        this.magasinier = magasinier;
    }

    public void setBon(BonLivraison bon) {
        this.bon = bon;
    }
    public void setClient(Client client) {
        this.client = client;
    }
    public void setMagasinier(Utilisateurs magasinier) {
        this.magasinier = magasinier;
    }
    public BonLivraison getBon() {
        return bon;
    }
    public Client getClient() {
        return client;
    }
    public Utilisateurs getMagasinier() {
        return magasinier;
    }
    
}
