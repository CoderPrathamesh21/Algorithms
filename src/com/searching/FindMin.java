package com.searching;

public class FindMin {
	
	public static void main(String args[]) {
		
		int arr[] = {16, 24, -6, 18, 29, 4, 37};
		
		System.out.println(findMin(arr));
	}
	
	static int findMin(int arr[]) {
		int min = arr[0];
		
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
				return min;
			}
		}
		
		return -1;
	}
	
	

}
