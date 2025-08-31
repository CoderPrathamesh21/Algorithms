package com.algorithms;

import java.util.Arrays;

// import java.util.Arrays;

public class MissingNumber {
	
	public static void main(String args[]) {
		
		int arr[] = {0, 1, 2, 4}; 
		
		System.out.println("Missing Number: " + missingNumber(arr));
	}

	static int missingNumber(int[] arr) {
		
		int i = 0;
		
		while (i < arr.length) {
			
			int correct = arr[i];
			
			if (arr[i] < arr.length && arr[i] != arr[correct]) {
				swap(arr, i, correct);
			}
			else 
			{
				i++;
			}
		}
		
		//Sorting directly with arrays.sort() gives us time complexity O(n log n)
		//Arrays.sort(arr);
		
		//case 1:- first search for missing number
		for (int index = 0; index < arr.length; index++) {
			if (arr[index] != index) {
				return index;
			}
		}
		// case 2:-return N
		return arr.length;
	}

	static void swap(int[] arr, int first, int second) {
		
		int temp = arr[first];
		arr[first] = arr[second];
		arr[second] = temp;
		
	}

}
