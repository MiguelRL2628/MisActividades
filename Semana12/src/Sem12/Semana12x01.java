

package Sem12;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

public class Semana12x01 {

    private static final String ARCHIVO = "agenda.txt";

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- AGENDA DE CONTACTOS ---");
            System.out.println("1. Registrar nuevo contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Modificar contacto");
            System.out.println("4. Mostrar todos los contactos");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    registrarContacto(teclado);
                    break;
                /*case 2:
                    System.out.println("Opción en desarrollo.");
                    break;
                case 3:
                    System.out.println("Opción en desarrollo.");
                    break;*/
                case 4:
                    mostrarContactos();
                    break;

                case 5:
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        teclado.close();
    }

    private static void registrarContacto(Scanner teclado) {

        System.out.print("Introduce el nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Introduce el teléfono: ");
        String telefono = teclado.nextLine();

        try (FileWriter fw = new FileWriter(ARCHIVO, true);
             PrintWriter pw = new PrintWriter(fw)) {

            pw.println(nombre + " | " + telefono);

            System.out.println("¡Contacto guardado con éxito!");

        } catch (IOException e) {
            System.out.println("Error al guardar el contacto: " + e.getMessage());
        }
    }

    private static void mostrarContactos() {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("La agenda está vacía (no hay archivo creado aún).");
            return;
        }

        System.out.println("\n--- LISTA DE CONTACTOS ---");

        try (Scanner lector = new Scanner(archivo)) {

            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                System.out.println(linea);
            }

        } catch (IOException e) {
            System.out.println("Error al leer la agenda: " + e.getMessage());
        }

        System.out.println("--------------------------");
    }
}
