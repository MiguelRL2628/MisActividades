package Actividades02;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class PilaTrabajos {

    static class Trabajo {
        String nombre;
        double nota;

        public Trabajo(String nombre, double nota) {
            this.nombre = nombre;
            this.nota = nota;
        }

        public void mostrar() {
            System.out.println(nombre + " - Nota: " + nota);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Deque<Trabajo> pila = new ArrayDeque<>();

        int opcion;

        do {
            System.out.println("\n=== PILA DE TRABAJOS ===");
            System.out.println("1. Agregar trabajo");
            System.out.println("2. Retirar trabajo");
            System.out.println("3. Mostrar pila");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre del estudiante: ");
                    String nombre = sc.nextLine();

                    System.out.print("Nota (0 a 20): ");
                    double nota = sc.nextDouble();
                    sc.nextLine();

                    if (nota < 0 || nota > 20) {
                        System.out.println("La nota debe estar entre 0 y 20.");
                    } else {
                        pila.push(new Trabajo(nombre, nota));
                        System.out.println("Trabajo agregado a la pila.");
                    }
                    break;

                case 2:
                    if (pila.isEmpty()) {
                        System.out.println("No hay trabajos en la pila.");
                    } else {
                        Trabajo retirado = pila.pop();
                        System.out.println("Trabajo retirado:");
                        retirado.mostrar();
                    }
                    break;

                case 3:
                    if (pila.isEmpty()) {
                        System.out.println("La pila esta vacia.");
                    } else {
                        System.out.println("Trabajos en la pila (del ultimo al primero):");
                        for (Trabajo t : pila) {
                            t.mostrar();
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
