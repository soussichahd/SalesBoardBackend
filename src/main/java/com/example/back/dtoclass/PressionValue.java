package com.example.back.dtoclass;

import java.util.List;

import com.example.back.table.Categorie;

public class PressionValue {
    
private Categorie c;

private float pressionliste[];
public PressionValue(){}
public PressionValue(Categorie c, float[] pressionliste) {
    this.c = c;
    this.pressionliste = pressionliste;
}
public void setC(Categorie c) {
    this.c = c;
}
public void setPressionliste(float[] pressionliste) {
    this.pressionliste = pressionliste;
}
public Categorie getC() {
    return c;
}
public float[] getPressionliste() {
    return pressionliste;
}





}
