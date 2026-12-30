package Actividades03;
import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class Ejercicio01x03 {

    public static boolean balanceada(String expresion) {
        Deque<Character> pila = new ArrayDeque<>();

        for (char c : expresion.toCharArray()) {

            if (c == '(' || c == '[' || c == '{') {
                pila.push(c);
            } else if (c == ')' || c == ']' || c == '}') {

                if (pila.isEmpty()) {
                    return false;
                }

                char apertura = pila.pop();

                if (c == ')' && apertura != '(') {
                    return false;
                }

                if (c == ']' && apertura != '[') {
                    return false;
                }

                if (c == '}' && apertura != '{') {
                    return false;
                }
            }
        }

        return pila.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una expresion: ");
        String expresion = sc.nextLine();

        if (balanceada(expresion)) {
            System.out.println("Expresion equilibrada.");
        } else {
            System.out.println("Expresion no equilibrada.");
        }

        sc.close();
    }
}