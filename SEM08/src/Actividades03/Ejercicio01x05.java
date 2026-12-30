package Actividades03;
import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class Ejercicio01x05 {

    public static void eliminar(
            Deque<Integer> pila, int valor) {

        Deque<Integer> auxiliar = new ArrayDeque<>();
        boolean encontrado = false;

        while (!pila.isEmpty()) {
            int elemento = pila.pop();

            if (elemento == valor && !encontrado) {
                encontrado = true;
            } else {
                auxiliar.push(elemento);
            }
        }

        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }

        if (!encontrado) {
            System.out.println("Elemento no encontrado.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Deque<Integer>[] pilas = new Deque[5];

        for (int k = 0; k < 5; k++) {
            pilas[k] = new ArrayDeque<>();
        }

        while (true) {
            System.out.print("Ingrese i (0 para terminar): ");
            int i = sc.nextInt();

            if (i == 0) {
                break;
            }

            if (Math.abs(i) > 5) {
                System.out.println("Valor de i incorrecto.");
                continue;
            }

            System.out.print("Ingrese j: ");
            int j = sc.nextInt();

            System.out.print("Ingrese k (-1 o 0): ");
            int k = sc.nextInt();

            Deque<Integer> pila = pilas[Math.abs(i) - 1];

            if (k == -1) {
                pila.clear();
            } else if (k == 0) {
                if (i > 0) {
                    pila.push(j);
                } else {
                    eliminar(pila, j);
                }
            } else {
                System.out.println("k debe ser -1 o 0.");
            }
        }

        for (int k = 0; k < 5; k++) {
            System.out.println("Pila P" + (k + 1) + ": "
                    + pilas[k]);
        }

        sc.close();
    }
}
