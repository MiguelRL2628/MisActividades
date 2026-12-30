package Actividades02;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Tinka {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        ArrayList<Integer> jugador = new ArrayList<>();
        ArrayList<Integer> ganadores = new ArrayList<>();

        System.out.println("=== LA TINKA ===");
        System.out.println("Ingresa 6 numeros diferentes del 1 al 45");

        while (jugador.size() < 6) {
            System.out.print("Numero " + (jugador.size() + 1) + ": ");
            int numero = sc.nextInt();

            if (numero < 1 || numero > 45) {
                System.out.println("Numero fuera de rango.");
            } else if (jugador.contains(numero)) {
                System.out.println("No puedes repetir numeros.");
            } else {
                jugador.add(numero);
            }
        }

        while (ganadores.size() < 6) {
            int numero = random.nextInt(45) + 1;

            if (!ganadores.contains(numero)) {
                ganadores.add(numero);
            }
        }

        int aciertos = 0;

        for (int numero : jugador) {
            if (ganadores.contains(numero)) {
                aciertos++;
            }
        }

        System.out.println("\nTus numeros: " + jugador);
        System.out.println("Numeros ganadores: " + ganadores);
        System.out.println("Cantidad de aciertos: " + aciertos);

        if (aciertos == 6) {
            System.out.println("¡Felicidades! Acertaste todos.");
        } else {
            System.out.println("Sigue practicando.");
        }

        sc.close();
    }
}

