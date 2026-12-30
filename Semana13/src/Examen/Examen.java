
package Examen;
import java.util.Random;
import java.util.Arrays;

public class Examen {

    public static void quickSort(int[] array, int inicio, int fin) {

        if (inicio < fin) {

            int pivote = particion(array, inicio, fin);

            quickSort(array, inicio, pivote - 1);
            quickSort(array, pivote + 1, fin);
        }
    }

    public static int particion(int[] array, int inicio, int fin) {

        int pivote = array[fin];
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {

            if (array[j] <= pivote) {

                i++;

                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[fin];
        array[fin] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        int[] xA = new int[500000];

        Random random = new Random();

        for (int i = 0; i < xA.length; i++) {

            xA[i] = random.nextInt(19999) - 9999;
        }

        System.out.println("500000 numeros generados correctamente.");
        System.out.println(Arrays.toString(xA));

        quickSort(xA, 0, xA.length - 1);

        System.out.println("\nNumeros ordenados mediante Quick Sort(entre rangos):");
      
        for (int i = 0; i < 5000; i++) {

            System.out.print(xA[i] + " ");

        }
        
    }
}

