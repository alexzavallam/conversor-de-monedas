package com.alexzavallam.conversion.de.monedas;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiClient {

    private static final String API_KEY = "d6a0ba7cc4399c3d24cfa59d";

    public double obtenerTasa(String base, String destino) {

        try {

            String direccion = "https://v6.exchangerate-api.com/v6/"
                    + API_KEY + "/latest/" + base;

            URL url = new URL(direccion);
            HttpURLConnection request = (HttpURLConnection) url.openConnection();
            request.connect();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(request.getInputStream()));

            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            JsonObject rates = json.getAsJsonObject("conversion_rates");

            return rates.get(destino).getAsDouble();

        } catch (Exception e) {

            System.out.println("Error consultando API");
            e.printStackTrace();
        }

        return 0;
    }

}