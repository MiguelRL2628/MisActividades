package Actividades03;
import java.util.Scanner;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.List;

public class Ejercicio02x05 {

    static class Repartidor {
        String seguridadSocial;
        String entidad;

        Repartidor(String seguridadSocial, String entidad) {
            this.seguridadSocial = seguridadSocial;
            this.entidad = entidad;
        }

        public String toString() {
            return "Seguro social: " + seguridadSocial
                    + " | Entidad: " + entidad;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Repartidor> lista = new LinkedList<>();

        // Lista inicial de ejemplo.
        lista.add(new Repartidor("111", "Entidad A"));
        lista.add(new Repartidor("222", "Entidad B"));

        Queue<Repartidor> cola = new ArrayDeque<>();

        System.out.print(
                "Cantidad de repartidores del dia: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Numero de seguro social: ");
            String ss = sc.nextLine();

            System.out.print("Entidad anunciada: ");
            String entidad = sc.nextLine();

            cola.add(new Repartidor(ss, entidad));
        }

        while (!cola.isEmpty()) {
            Repartidor nuevo = cola.remove();
            boolean encontrado = false;

            for (Repartidor actual : lista) {
                if (actual.seguridadSocial.equals(
                        nuevo.seguridadSocial)) {

                    actual.entidad = nuevo.entidad;
                    encontrado = true;
                    break;
                }
            }

            if (!encontrado) {
                lista.add(nuevo);
            }
        }

        System.out.println("\nLista actualizada:");

        for (Repartidor r : lista) {
            System.out.println(r);
        }

        sc.close();
    }
}