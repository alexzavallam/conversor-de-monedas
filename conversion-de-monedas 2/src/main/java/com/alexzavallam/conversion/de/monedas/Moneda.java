package com.alexzavallam.conversion.de.monedas;

public class Moneda {

    private String base;
    private String destino;
    private double tasa;

    public Moneda(String base, String destino, double tasa) {
        this.base = base;
        this.destino = destino;
        this.tasa = tasa;
    }

    public String getBase() {
        return base;
    }

    public String getDestino() {
        return destino;
    }

    public double getTasa() {
        return tasa;
    }
}