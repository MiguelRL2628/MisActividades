package Semana10;
import java.util.Arrays;

public class Sema10x02 {
	
    public static int busqBinaria(int[] xVector, int origen) {
        int bajo = 0;
        int alto = xVector.length - 1;
        int medio, contador = 0;

        while (bajo <= alto) {
            medio = (bajo + alto) / 2;

            if (xVector[medio] == origen) {
                for (int i = 0; i < xVector.length; i++) {
                    if (xVector[i] == origen) {
                        System.out.println("Encontrado en [" + i + "]");
                        contador++;
                    }
                }
                return contador;
           }
            else if (xVector[medio] < origen)
                bajo = medio + 1;
            else
                alto = medio - 1;
        }
        System.out.println("No encontrado");
        return 0;
    }

    public static void main(String[] args) {
	    int[] xA= {-5,-1,2,3,3,3,3,3,7,8,9,14};
	    System.out.println(Arrays.toString(xA));
	    int x;
	    x=busqBinaria(xA,3);
	 
    }

}