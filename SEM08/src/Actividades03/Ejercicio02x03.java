package Actividades03;
import java.util.Scanner;
import java.util.Queue;
import java.util.ArrayDeque;

public class Ejercicio02x03{

    static class Cliente {
        int numero;
        int carrito;

        Cliente(int numero, int carrito) {
            this.numero = numero;
            this.carrito = carrito;
        }

        public String toString() {
            return "Cliente " + numero
                    + " (carrito " + carrito + ")";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Queue<Integer> carritos = new ArrayDeque<>();

        for (int i = 1; i <= 25; i++) {
            carritos.add(i);
        }

        Queue<Cliente>[] cajas = new Queue[3];

        for (int i = 0; i < 3; i++) {
            cajas[i] = new ArrayDeque<>();
        }

        int numeroCliente = 1;

        while (true) {
            System.out.println("\n1. Llega cliente");
            System.out.println("2. Cliente paga");
            System.out.println("3. Mostrar estado");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            int opcion = sc.nextInt();

            if (opcion == 0) {
                break;
            }

            if (opcion == 1) {
                if (carritos.isEmpty()) {
                    System.out.println(
                            "No hay carritos. El cliente espera.");
                } else {
                    int carrito = carritos.remove();

                    int caja = 0;

                    for (int i = 1; i < 3; i++) {
                        if (cajas[i].size()
                                < cajas[caja].size()) {
                            caja = i;
                        }
                    }

                    Cliente cliente = new Cliente(
                            numeroCliente++, carrito);

                    cajas[caja].add(cliente);

                    System.out.println(cliente
                            + " asignado a la caja "
                            + (caja + 1));
                }

            } else if (opcion == 2) {
                System.out.print("Numero de caja (1-3): ");
                int caja = sc.nextInt() - 1;

                if (caja < 0 || caja >= 3
                        || cajas[caja].isEmpty()) {
                    System.out.println(
                            "Caja invalida o vacia.");
                } else {
                    Cliente cliente = cajas[caja].remove();

                    carritos.add(cliente.carrito);

                    System.out.println(cliente
                            + " pago. Carrito liberado.");
                }

            } else if (opcion == 3) {
                System.out.println("Carritos disponibles: "
                        + carritos);

                for (int i = 0; i < 3; i++) {
                    System.out.println("Caja " + (i + 1)
                            + ": " + cajas[i]);
                }
            }
        }

        sc.close();
    }
}
