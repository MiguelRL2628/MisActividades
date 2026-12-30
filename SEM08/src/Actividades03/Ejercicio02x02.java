package Actividades03;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Arrays;

public class Ejercicio02x02{

    public static <T> boolean sonIdenticas(
            Queue<T> cola1, Queue<T> cola2) {

        return cola1.equals(cola2)
                || Arrays.equals(
                    cola1.toArray(), cola2.toArray());
    }

    public static void main(String[] args) {
        Queue<Integer> cola1 = new ArrayDeque<>();
        Queue<Integer> cola2 = new ArrayDeque<>();

        cola1.add(10);
        cola1.add(20);
        cola1.add(30);

        cola2.add(10);
        cola2.add(20);
        cola2.add(30);
        
        System.out.println(cola1);
        System.out.println(cola2);

        if (sonIdenticas(cola1, cola2)) {
            System.out.println("Las colas son identicas.");
        } else {
            System.out.println("Las colas son diferentes.");
        }
    }
}
