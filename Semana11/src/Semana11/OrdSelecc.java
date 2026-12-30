package Semana11;
import java.util.Arrays;
public class OrdSelecc {
    public static void seleccion(int[] xVector) {
        int n = xVector.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
            	if (xVector[j] < xVector[minIndex]) {
                    minIndex = j; 
                 } 
            }
            if (minIndex != i) {
                int temp = xVector[i];
                xVector[i] = xVector[minIndex];
                xVector[minIndex] = temp;
            } 
        }    
    }
    public static void main(String[] args) {
        int[] xA={7,-5,8,4,3,1,8,9,0,8};
        System.out.println(Arrays.toString(xA));
        seleccion(xA);
        System.out.println(Arrays.toString(xA));
    }
}