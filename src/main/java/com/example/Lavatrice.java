package com.example;

public class Lavatrice extends Elettrodomestico{
    private double capacitaDiCaricoKg;
    private int giriAlMinutoDellaCentrifuga;
    private String classeEnergetica;

    public Lavatrice(double capacitaDiCaricoKg,int giriAlMinutoDellaCentrifuga,String classeEnergetica,String marca, String modello, double prezzoInEuro, int mesiDiGaranzia){
        super(marca,modello,prezzoInEuro,mesiDiGaranzia);
        this.capacitaDiCaricoKg = capacitaDiCaricoKg;
        this.giriAlMinutoDellaCentrifuga = giriAlMinutoDellaCentrifuga;
        this.classeEnergetica = classeEnergetica;
    }
    
    public Lavatrice(Lavatrice l){
        super(l.marca,l.modello,l.prezzoInEuro,l.mesiDiGaranzia);
        this.capacitaDiCaricoKg = capacitaDiCaricoKg;
        this.giriAlMinutoDellaCentrifuga = giriAlMinutoDellaCentrifuga;
        this.classeEnergetica = classeEnergetica;
    }

    public double getCapacitaDiCaricoKg() {
        return capacitaDiCaricoKg;
    }

    public void setCapacitaDiCaricoKg(double capacitaDiCaricoKg) {
        this.capacitaDiCaricoKg = capacitaDiCaricoKg;
    }

    public int getGiriAlMinutoDellaCentrifuga() {
        return giriAlMinutoDellaCentrifuga;
    }

    public void setGiriAlMinutoDellaCentrifuga(int giriAlMinutoDellaCentrifuga) {
        this.giriAlMinutoDellaCentrifuga = giriAlMinutoDellaCentrifuga;
    }

    public String getClasseEnergetica() {
        return classeEnergetica;
    }

    public void setClasseEnergetica(String classeEnergetica) {
        this.classeEnergetica = classeEnergetica;
    }

    @Override
    public String toString() {
        return super.toString() +"capacità: "+ capacitaDiCaricoKg + "giri al minuto della centrifuga: " + giriAlMinutoDellaCentrifuga + " classe energetica: " + classeEnergetica;
    }
    
}
