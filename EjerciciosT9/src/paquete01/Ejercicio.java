/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio {
    
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        int cantidad;
        int contador = 0;

        System.out.println("Ingrese la cantidad de marcas que desea registrar: ");
        cantidad = entrada.nextInt();

        String[] marcas = new String[cantidad];

        while (contador < cantidad) {

            System.out.println("Ingrese la marca " + (contador + 1) + ": ");
            String marca = entrada.next();

            char inicial = marca.charAt(0);
            String inicialDos = String.valueOf(inicial);

            if (inicialDos.equalsIgnoreCase("A")
                    || inicialDos.equalsIgnoreCase("C")
                    || inicialDos.equalsIgnoreCase("T")) {

                System.out.println("Esta marca no es válida. Ingrese otra marca.");

            } else {marcas[contador] = marca; contador++;}
        }

        System.out.println("\n--- MARCAS REGISTRADAS ---");

        for (int i = 0; i < cantidad; i++) {
            System.out.println((i + 1) + ". " + marcas[i]);
        }

    }
}
