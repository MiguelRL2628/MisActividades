package Semana12;

import java.util.Arrays;

public class Mergesort {
	public static void mergeSort(int[] arr, int start, int end) {
	    if (start >= end) return;
	    int mid = (start + end) / 2;
	    mergeSort(arr, start, mid);
	    mergeSort(arr, mid + 1, end);
	    merge(arr, start, mid, end);
	}
	public static void merge(int[] arr, int start, int mid, int end) {
	    int[] temp = new int[end - start + 1];
	    int i = start, j = mid + 1, k = 0;
	    while (i <= mid && j <= end) {
	        if (arr[i] <= arr[j]) {  // i = 4, j = 5, start = 4, mid = 4, end = 5, arr[i] = 9, arr[j] = 82, temp = []
	            temp[k++] = arr[i++];
	        } else {
	            temp[k++] = arr[j++];
	        }
	    }
	    while (i <= mid) temp[k++] = arr[i++];
	    while (j <= end) temp[k++] = arr[j++];
	    for (int t = 0; t < temp.length; t++) {
	        arr[start + t] = temp[t];
	    }
	}

	public static void main(String[] args) {
		int[] xA={-5,7,-5,8,4,3,1,8,9,0,8,9,14,7,-5,4,1,0,19,49};
		System.out.println(Arrays.toString(xA));
		mergeSort(xA,0,19);
		System.out.println(Arrays.toString(xA));

	}

}
