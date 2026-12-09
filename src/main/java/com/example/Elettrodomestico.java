package com.example;

public class Elettrodomestico {
    protected String marca;
    protected String modello;
    protected double prezzoInEuro;
    protected int mesiDiGaranzia;

    public Elettrodomestico(String marca, String modello, double prezzoInEuro, int mesiDiGaranzia) {
        this.marca = marca;
        this.modello = modello;
        this.prezzoInEuro = prezzoInEuro;
        this.mesiDiGaranzia = mesiDiGaranzia;
    }
    public Elettrodomestico(Elettrodomestico e){
        this.marca = e.marca;
        this.modello = e.modello;
        this.prezzoInEuro = e.prezzoInEuro;
        this.mesiDiGaranzia = e.mesiDiGaranzia;
    }
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public double getPrezzoInEuro() {
        return prezzoInEuro;
    }

    public void setPrezzoInEuro(double prezzoInEuro) {
        this.prezzoInEuro = prezzoInEuro;
    }

    public int getMesiDiGaranzia() {
        return mesiDiGaranzia;
    }

    public void setMesiDiGaranzia(int mesiDiGaranzia) {
        this.mesiDiGaranzia = mesiDiGaranzia;
    }

    @Override
    public String toString() {
        return "Elettrodomestico [marca=" + marca + ", modello=" + modello + ", prezzoInEuro=" + prezzoInEuro
                + ", mesiDiGaranzia=" + mesiDiGaranzia + "]";
    }
    
}
