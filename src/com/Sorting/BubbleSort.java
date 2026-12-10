package com.Sorting;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		int[] arr = {5, 2, 4, 1, 3};
		
		
		bubbleSortAsc(arr);
		System.out.println(Arrays.toString(arr));
		
		bubbleSortDesc(arr);
		System.out.println(Arrays.toString(arr));
		
	}
	
	static void bubbleSortAsc(int[] arr) {
		
		for(int i = 0 ; i < arr.length-1 ; i++) {
			for(int j = 0 ; j < arr.length-i-1;  j ++) {
				if( arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
	}
	
	static void bubbleSortDesc(int[] arr) {
		
		for(int i = 0 ; i < arr.length-1 ; i++) {
			for(int j = 0 ; j < arr.length-i-1;  j ++) {
				if( arr[j] < arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		
	}

}
