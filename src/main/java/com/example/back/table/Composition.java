package com.example.back.table;
import jakarta.persistence.*;

@Entity
@Table(name = "composition")
public class Composition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "id")
    private Long id;

    @Column(name = "id_categorie", nullable = false)
    private Long idCategorie;

    @Column(name = "id_caracteristique", nullable = false)
    private Long idCaracteristique;

    public Composition() {}

    public Composition(Long idCategorie, Long idCaracteristique) {
        this.idCategorie = idCategorie;
        this.idCaracteristique = idCaracteristique;
    }


    public Long getIdComposition() {
        return id;
    }

    public void setIdComposition(Long idComposition) {
        this.id= idComposition;
    }

    public Long getIdCategorie() {
        return idCategorie;
    }

    public void setIdCategorie(Long idCategorie) {
        this.idCategorie = idCategorie;
    }

    public Long getIdCaracteristique() {
        return idCaracteristique;
    }

    public void setIdCaracteristique(Long idCaracteristique) {
        this.idCaracteristique = idCaracteristique;
    }

   
}
