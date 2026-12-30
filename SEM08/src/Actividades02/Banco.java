package Actividades02;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class Banco {

    static class Persona {
        String nombre;
        double monto;

        public Persona(String nombre, double monto) {
            this.nombre = nombre;
            this.monto = monto;
        }

        public void mostrar() {
            System.out.println(nombre + " - S/ " + monto);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Queue<Persona> cola = new ArrayDeque<>();

        int opcion;

        do {
            System.out.println("\n=== BANCO DE LA NACION ===");
            System.out.println("1. Registrar persona");
            System.out.println("2. Atender persona");
            System.out.println("3. Mostrar cola");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Monto (S/): ");
                    double monto = sc.nextDouble();
                    sc.nextLine();

                    if (monto < 0) {
                        System.out.println("El monto no puede ser negativo.");
                    } else {
                        cola.offer(new Persona(nombre, monto));
                        System.out.println("Persona registrada.");
                    }
                    break;

                case 2:
                    Persona atendida = cola.poll();

                    if (atendida == null) {
                        System.out.println("No hay personas en la cola.");
                    } else {
                        System.out.println("Persona atendida:");
                        atendida.mostrar();
                    }
                    break;

                case 3:
                    if (cola.isEmpty()) {
                        System.out.println("La cola esta vacia.");
                    } else {
                        System.out.println("Personas en espera:");
                        for (Persona p : cola) {
                            p.mostrar();
                        }
                    }
                    break;

                case 4:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}

