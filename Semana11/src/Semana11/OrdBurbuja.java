package Semana11;
import java.util.Arrays;
public class OrdBurbuja {
    public static void burbuja(int[] xVector) {
        int n = xVector.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (xVector[j] > xVector[j + 1]) {
                int temp = xVector[j];
                xVector[j] = xVector[j + 1];
                xVector[j + 1] = temp;
                } 
            } 
        }
    }
    public static void main(String[] args) {
        int[] xA={7,-5,8,4,3,1,8,9,0,8};
        System.out.println(Arrays.toString(xA));
        burbuja(xA);
        System.out.println(Arrays.toString(xA));
    }
    }
