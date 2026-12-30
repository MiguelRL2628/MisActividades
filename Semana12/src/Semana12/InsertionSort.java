package Semana12;

import java.util.Arrays;

public class InsertionSort {
	public static void insertionSort(int[] array) {
	    int n = array.length;
	    for (int i = 1; i < n; i++) {
	        int key = array[i];  // i = 2, key = 13, j = 1, n = 7
	        int j = i - 1;
	        while (j >= 0 && array[j] > key) {
	            array[j + 1] = array[j];
	            j--;
	        }
	        array[j + 1] = key;
	    }
	}

	public static void main(String[] args) {
		int[] xA={-5,7,-5,8,4,3,1,8,9,0,8,9,14,7,-5,4,1,0,19,49};
		System.out.println(Arrays.toString(xA));
		insertionSort(xA);
		System.out.println(Arrays.toString(xA));

	}

}
