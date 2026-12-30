package Semana12;
import java.util.Arrays;
public class QuickSort {
	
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
		int[] xA={-5,7,-5,8,4,3,1,8,9,0,8,9,14,7,-5,4,1,0,19,49};
		System.out.println(Arrays.toString(xA));
		quickSort(xA,0,19);
		System.out.println(Arrays.toString(xA));
	}
}