package Actividades03;
import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class Ejercicio01x07{

    public static long ackermann(int m, int n) {
        if (m < 0 || n < 0) {
            throw new IllegalArgumentException(
                    "Los valores deben ser positivos o cero.");
        }

        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(m);

        long resultado = n;

        while (!pila.isEmpty()) {
            int actual = pila.pop();

            if (actual == 0) {
                resultado++;
            } else if (resultado == 0) {
                resultado = 1;
                pila.push(actual - 1);
            } else {
                resultado--;
                pila.push(actual - 1);
                pila.push(actual);
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese m: ");
        int m = sc.nextInt();

        System.out.print("Ingrese n: ");
        int n = sc.nextInt();

        try {
            System.out.println("Ackermann = " + ackermann(m, n));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
