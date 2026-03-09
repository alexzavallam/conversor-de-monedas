package com.alexzavallam.conversor.ui;

import com.alexzavallam.conversor.service.ConversorMoneda;

import java.util.Scanner;

public class Menu {

    public void iniciar() {

        Scanner scanner = new Scanner(System.in);
        ConversorMoneda conversor = new ConversorMoneda();

        int opcion = 0;

        while (opcion != 7) {

            System.out.println("""

            *****************************
            CONVERSOR DE MONEDAS
            *****************************

            1) USD -> CLP
            2) CLP -> USD
            3) USD -> ARS
            4) ARS -> USD
            5) USD -> BRL
            6) BRL -> USD
            7) Salir

            Elija una opción válida:
            """);

            opcion = scanner.nextInt();

            if (opcion == 7) {
                System.out.println("Finalizando programa...");
                break;
            }

            System.out.println("Ingrese el monto:");
            double monto = scanner.nextDouble();

            conversor.convertir(opcion, monto);

        }

    }

}