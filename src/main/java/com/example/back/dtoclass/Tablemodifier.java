package com.example.back.dtoclass;
//catte classe est utiliser lors de modification du produit elle contient l idCarcateristiqye et valeureur
public class Tablemodifier {
        private    Long idCar;
        private  float valeur;
        public Tablemodifier(){}
        public Tablemodifier(Long idCar, float valeur) {
            this.idCar = idCar;
            this.valeur = valeur;
        }
        public Long getidCar() {
            return idCar;
        }
        public float getvaleur() {
            return valeur;
        }
        public void setidCar(Long idCar) {
            this.idCar = idCar;
        }
        public void setvaleur(float valeur) {
            this.valeur = valeur;
        }
        
}
