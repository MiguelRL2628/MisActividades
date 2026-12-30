package Actividades03;
import java.util.Scanner;

public class Ejercicio01x02{

    public static boolean comprobar(String cadena) {
        int separador = cadena.indexOf('&');

        if (separador == -1 ||
            separador != cadena.lastIndexOf('&')) {
            return false;
        }

        String x = cadena.substring(0, separador);
        String y = cadena.substring(separador + 1);

        String inversa = new StringBuilder(y)
                .reverse().toString();

        return x.equals(inversa);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cadena x&y: ");
        String cadena = sc.nextLine();

        if (comprobar(cadena)) {
            System.out.println("Las cadenas son inversas.");
        } else {
            System.out.println("Las cadenas no son inversas.");
        }

        sc.close();
    }
}