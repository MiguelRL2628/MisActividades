package Actividades03;
import java.util.Scanner;
import java.util.Random;
import java.util.Queue;
import java.util.ArrayDeque;

public class Ejercicio02x01 {

    public static void main(String[] args) {
        Random random = new Random();

        Queue<Integer> original = new ArrayDeque<>();

        for (int i = 0; i < 100; i++) {
            int numero = random.nextInt(51) - 25;
            original.add(numero);
        }

        System.out.println("Cola original:");
        System.out.println(original);

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Crear cola de negativos? (s/n): ");
        String respuesta = sc.nextLine();

        if (respuesta.equalsIgnoreCase("s")) {
            Queue<Integer> negativos = new ArrayDeque<>();

            for (int numero : original) {
                if (numero < 0) {
                    negativos.add(numero);
                }
            }

            System.out.println("Cola de negativos:");
            System.out.println(negativos);
        }

        sc.close();
    }
}