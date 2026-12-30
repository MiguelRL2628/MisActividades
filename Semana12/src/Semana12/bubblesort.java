package Semana12;

import java.util.Arrays;

public class bubblesort {
	
	public static void bubbleSort(int[] array) {
	    int n = array.length;
	    for (int i = 0; i < n - 1; i++) {
	        for (int j = 0; j < n - i - 1; j++) {
	            if (array[j] > array[j + 1]) {  // i = 0, j = 3, n = 7, array[j] = 43, array[j+1] = 9
	                // Swap adjacent elements
	                int temp = array[j];
	                array[j] = array[j + 1];
	                array[j + 1] = temp;
	            }
	        }
	    }
	}

	public static void main(String[] args) {
		int[] xA={-5,7,-5,8,4,3,1,8,9,0,8,9,14,7,-5,4,1,0,19,49};
		System.out.println(Arrays.toString(xA));
		bubbleSort(xA);
		System.out.println(Arrays.toString(xA));

	}

}
