package Semana10;

public class Sem10x02 {

    public static void BusquedaLineal(int[] xVector, int origen) {
        boolean encontrado = false;

        System.out.print("Encontrado en los indices = [");

        for (int i = 0; i < xVector.length; i++) {
            if (xVector[i] == origen) {
                if (encontrado)
                    System.out.print(", ");

                System.out.print(i);
                encontrado = true;
            }
        }
      
        System.out.println(encontrado ? "]" : "Sin indices encontrados]");
   
    }

    public static void main(String[] args) {

        int[] xA = {8,-5,8,3,8,7,4,8,1,8,9,8};

        BusquedaLineal(xA, 8);
    }
}
