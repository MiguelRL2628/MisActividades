package Actividades03;
import java.util.*;

public class Ejercicio01x01 {

    public static <T> void copiarPila(
            Deque<T> fuente, Deque<T> destino) {

        destino.clear();

        Deque<T> auxiliar = new ArrayDeque<>();

        while (!fuente.isEmpty()) {
            auxiliar.push(fuente.pop());
        }

        while (!auxiliar.isEmpty()) {
            T elemento = auxiliar.pop();
            fuente.push(elemento);
            destino.push(elemento);
        }
    }

    public static void main(String[] args) {
        Deque<Integer> pila1 = new ArrayDeque<>();
        Deque<Integer> pila2 = new ArrayDeque<>();

        pila1.push(10);
        pila1.push(20);
        pila1.push(30);

        copiarPila(pila1, pila2);

        System.out.println("Pila original: " + pila1);
        System.out.println("Pila copiada: " + pila2);
    }
}
