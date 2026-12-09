package com.example;

import java.util.ArrayList;

public class Negozio {
    private ArrayList<Elettrodomestico> prodotti = new ArrayList<>();

    public void rimuoviProdotto(Elettrodomestico prodotto) {
        prodotti.remove(prodotto);
    }
    
    public void modificaProdotto(int index, Elettrodomestico prodotto) {
        prodotti.set(index, prodotto);
    }

    public void inserisciLavatrice(Lavatrice l) {
        prodotti.add(l);
    }

    public void inserisciTelevisore(Televisore t) {
        prodotti.add(t);
    }

}
