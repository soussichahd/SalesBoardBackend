package com.example.back.table;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "clientage")
public class Clientage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateurs utilisateur;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @Column(name = "date_ajoute", nullable = false)
    private LocalDate dateAjoute ;
    
   public Clientage(){}

    public Clientage(Utilisateurs utilisateur, Client client) {
        this.utilisateur = utilisateur;
        this.client = client;
        this.dateAjoute =  LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Utilisateurs getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(Utilisateurs utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public LocalDate getDateAjoute() {
        return dateAjoute;
    }

    public void setDateAjoute(LocalDate dateAjoute) {
        this.dateAjoute = dateAjoute;
    }
}
