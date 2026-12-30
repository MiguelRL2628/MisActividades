package Actividades03;
import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class Ejercicio01x06 {

    public static boolean esPalindromo(String frase) {
        frase = frase.toLowerCase()
                     .replaceAll("[^a-záéíóúüñ0-9]", "");

        Deque<Character> pila = new ArrayDeque<>();

        for (char c : frase.toCharArray()) {
            pila.push(c);
        }

        for (char c : frase.toCharArray()) {
            if (pila.pop() != c) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una frase: ");
        String frase = sc.nextLine();

        if (esPalindromo(frase)) {
            System.out.println("Es palindromo.");
        } else {
            System.out.println("No es palindromo.");
        }

        sc.close();
    }
}