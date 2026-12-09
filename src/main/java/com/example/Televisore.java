package com.example;

public class Televisore extends Elettrodomestico{
    private int dimensioneDelloSchermoInPollici;
    private String tipoDiSchermo;

    public Televisore(int dimensioneDelloSchermoInPollici,String tipoDiSchermo,String marca, String modello, double prezzoInEuro, int mesiDiGaranzia){
        super(marca, modello, prezzoInEuro, mesiDiGaranzia);
        this.dimensioneDelloSchermoInPollici = dimensioneDelloSchermoInPollici;
        this.tipoDiSchermo = tipoDiSchermo;
    }

     public Televisore(Televisore t){
        super(t.marca,t.modello,t.prezzoInEuro,t.mesiDiGaranzia);
        this.dimensioneDelloSchermoInPollici = dimensioneDelloSchermoInPollici;
        this.tipoDiSchermo = tipoDiSchermo ;
    }

    public int getDimensioneDelloSchermoInPollici() {
        return dimensioneDelloSchermoInPollici;
    }

    public void setDimensioneDelloSchermoInPollici(int dimensioneDelloSchermoInPollici) {
        this.dimensioneDelloSchermoInPollici = dimensioneDelloSchermoInPollici;
    }

    public String getTipoDiSchermo() {
        return tipoDiSchermo;
    }

    public void setTipoDiSchermo(String tipoDiSchermo) {
        this.tipoDiSchermo = tipoDiSchermo;
    }

    @Override
    public String toString() {
        return super.toString() + "dimensione dello schermo in pollici: "+ dimensioneDelloSchermoInPollici + "tipo di schermo: "+tipoDiSchermo;
    }

    
}
