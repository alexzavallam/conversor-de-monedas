package com.alexzavallam.conversion.de.monedas;

import com.alexzavallam.conversor.api.ApiClient;

public class ConversorMoneda {

    ApiClient api = new ApiClient();

    public void convertir(int opcion, double monto) {

        String base = "";
        String destino = "";

        switch (opcion) {

            case 1 -> { base = "USD"; destino = "CLP"; }
            case 2 -> { base = "CLP"; destino = "USD"; }
            case 3 -> { base = "USD"; destino = "ARS"; }
            case 4 -> { base = "ARS"; destino = "USD"; }
            case 5 -> { base = "USD"; destino = "BRL"; }
            case 6 -> { base = "BRL"; destino = "USD"; }

            default -> {
                System.out.println("Opción inválida");
                return;
            }
        }

        double tasa = api.obtenerTasa(base, destino);
        double resultado = monto * tasa;

        System.out.println("Resultado: " + resultado + " " + destino);

    }

}