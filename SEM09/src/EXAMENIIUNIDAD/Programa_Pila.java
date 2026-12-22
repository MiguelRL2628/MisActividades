package EXAMENIIUNIDAD;
import java.util.ArrayList;
import java.util.Scanner;
public class Programa_Pila {

    public static void menu() {
        System.out.println("Menu de Opciones BUSQUEDAS");
        System.out.println("1. Agregar nueva busqueda");
        System.out.println("2. Eliminar ultima busqueda");
        System.out.println("3. Mostrar ultima busqueda");
        System.out.println("4. Mostrar todo el historial");
        System.out.println("5. Salir");
        System.out.print("Elija opcion <1-5>: ");
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        ArrayList<String> xPalabras = new ArrayList<>();
        ArrayList<String> xWeb = new ArrayList<>();
        ArrayList<String> xTipo = new ArrayList<>();

        int opc;

        do {
            menu();
            opc = teclado.nextInt();
            teclado.nextLine();

            switch (opc) {

                case 1:
                    System.out.print("Ingrese palabras: ");
                    xPalabras.add(teclado.nextLine());
                    System.out.print("Ingrese direccion web: ");
                    xWeb.add(teclado.nextLine());
                    System.out.print("Ingrese tipo de fichero: ");
                    xTipo.add(teclado.nextLine());
                    System.out.println("Busqueda guardada");
                    break;

                case 2:
                    if (!xPalabras.isEmpty()) {
                        xPalabras.removeLast();
                        xWeb.removeLast();
                        xTipo.removeLast();
                    } else {
                        System.out.println("No hay busquedas");
                    }
                    break;

                case 3:
                    if (!xPalabras.isEmpty()) {
                        int ultimo = xPalabras.size() - 1;
                        System.out.println(xPalabras.get(ultimo));
                        System.out.println(xWeb.get(ultimo));
                        System.out.println(xTipo.get(ultimo));
                    } else {
                        System.out.println("No hay busquedas");
                    }
                    break;

                case 4:
                    System.out.println(xPalabras);
                    System.out.println(xWeb);
                    System.out.println(xTipo);
                    break;

                default:
                    System.out.println("Opcion no permitida");
            }

        } while (opc != 5);

    }
}

