package com.example.back.table;



import jakarta.persistence.*;


@Entity
@Table(name = "produits")
public class Produits {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_utilisateur")
   private Long idUtilisateur;

    @Column(name = "reference")
    private String reference;

    @Column(name = "designation")
    private String designation;

    @Column(name = "prix_ht")
    private float prixHt;

    @Column(name = "prix_ttc")
    private float prixTtc;

    @Column(name = "quantitestock")
    private float quantitestock;

    @Column(name = "image_chemin")
    private String imageChemin;
     
    @ManyToOne
    @JoinColumn(name = "id_categorie")
    private Categorie categorie;


    @Column(name = "description")
    private String description;

    public Produits() {
    }

    public Produits(Long idUtilisateur,Long id, String reference, String designation, float prixHt, float prixTtc,
    float quantitestock, String imageChemin, Categorie categorie, String description) {
            this.idUtilisateur = idUtilisateur;
            this.reference = reference;
            this.designation = designation;
            this.prixHt = prixHt;
            this.prixTtc = prixTtc;
            this.quantitestock = quantitestock;
            this.imageChemin = imageChemin;
            this.categorie = categorie;
            this.description = description;
}


    public String getDescription() {
        return description;
    }

    public Long getId() {
        return id;
    }

    public String getReference() {
        return reference;
    }

    public String getDesignation() {
        return designation;
    }

    public float getPrixHt() {
        return prixHt;
    }

    public float getPrixTtc() {
        return prixTtc;
    }

    public float getQuantitestock() {
        return quantitestock;
    }

    public String getImageChemin() {
        return imageChemin;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setPrixHt(float prixHt) {
        this.prixHt = prixHt;
    }

    public void setPrixTtc(float prixTtc) {
        this.prixTtc = prixTtc;
    }

    public void setQuantitestock(float quantitestock) {
        this.quantitestock = quantitestock;
    }

    public void setImageChemin(String imageChemin) {
        this.imageChemin = imageChemin;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public void setDescription(String description) {
        this.description = description;
    }
   

    public Long getIdUtilisateur() {
        return idUtilisateur;
    }
    
    public void setIdUtilisateur(Long idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }










}
