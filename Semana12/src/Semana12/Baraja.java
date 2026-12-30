package Semana12;
import java.util.Random;
import java.util.Scanner;

public class Baraja {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random aleatorio = new Random();

        int opcion;

        do {
            System.out.println("\n===== BARAJA ESPAÑOLA =====");
            System.out.println("0) Salir del programa");
            System.out.println("1) Extraer una carta");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    int[] numeros = {1, 2, 3, 4, 5, 6, 7, 10, 11, 12};

                    String[] palos = {
                        "oros", "copas", "espadas", "bastos"
                    };

                    int numero = numeros[aleatorio.nextInt(10)];
                    String palo = palos[aleatorio.nextInt(4)];

                    System.out.println("Carta extraida: " + numero + " de " + palo);
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
