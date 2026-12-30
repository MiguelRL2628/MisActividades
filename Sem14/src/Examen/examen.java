package Examen;
import java.util.Random;
public class examen {

    public static boolean esPalindromo(String palabra) {
        int inicio = 0;
        int fin = palabra.length() - 1;

        while (inicio < fin) {
            if (palabra.charAt(inicio) != palabra.charAt(fin)) {
                return false;
            }
            inicio++;
            fin--;
        }
        return true;
    }

    public static void main(String[] args) {

        String[] palabras = {
            "oso", "casa", "radar", "java", "reconocer", "balcon",
            "perro", "ala", "sol", "salas", "nivel", "sometemos",
            "mesa", "ana", "programa", "oro", "gato", "rallar",
            "neuquen", "luz", "somos", "papel", "kayak", "anilina",
            "avion", "ojo", "libro", "tener", "arbol", "padre",
            "salas", "correr", "anana", "motor", "amor", "reconocer"
        };

        Random rdm = new Random();
        int palindromas = 0;
        int noPalindromas = 0;

        System.out.println("LISTA DE 30 PALABRAS ALEATORIAS");

        for (int i = 0; i < 30; i++) {

            int indice = rdm.nextInt(palabras.length);
            String palabra = palabras[indice];

            System.out.print((i+1) + ". " + palabra);

            if (esPalindromo(palabra)) {
                System.out.println(" - Es palindroma");
                palindromas++;
            } else {
                System.out.println(" - No es palindroma");
                noPalindromas++;
            }
        }

        System.out.println("\nRESULTADOS");
        System.out.println("Palabras palindromas: " + palindromas);
        System.out.println("Palabras no palindromas: " + noPalindromas);
    }
}
