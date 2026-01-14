package com.example.back.dtoclass;

import java.util.List;
import com.example.back.table.*;
public class ClientDTO {
    private Client client;
    private int age;
    private int periode;
    private List<Commande> liste;

    
    public ClientDTO() {
    }

    public ClientDTO(Client client, int age, int periode, List<Commande> liste) {
        this.client = client;
        this.age = age;
        this.periode = periode;
        this.liste = liste;
    }

    // Getters et Setters
    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getPeriode() {
        return periode;
    }

    public void setPeriode(int periode) {
        this.periode = periode;
    }

    public List<Commande> getListe() {
        return liste;
    }

    public void setListe(List<Commande> liste) {
        this.liste = liste;
    }


}
