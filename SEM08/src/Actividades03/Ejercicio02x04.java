package Actividades03;
import java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.math.BigInteger;
import java.io.IOException;
import java.util.List;

public class Ejercicio02x04{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ruta del archivo: ");
            String ruta = sc.nextLine();

            Path archivo = Paths.get(ruta);
            List<String> lineas = Files.readAllLines(archivo);

            BigInteger suma = BigInteger.ZERO;

            for (String linea : lineas) {
                if (!linea.trim().isEmpty()) {
                    BigInteger numero =
                            new BigInteger(linea.trim());

                    suma = suma.add(numero);
                }
            }

            System.out.println("Suma total: " + suma);

        } catch (IOException e) {
            System.out.println(
                    "Error al leer el archivo: "
                    + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println(
                    "El archivo contiene un numero invalido.");
        }

        sc.close();
    }
}