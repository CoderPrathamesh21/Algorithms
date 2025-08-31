package com.searching;

public class LinearSearch {
	
	public static void main(String args[]) {
		
		int arr[] = {18, 14, 25, 29, 19, 41};
		
		int target = 29;
		
		int ans = linearSearch(arr, target);
		System.out.println(ans);
	}
	
	static int linearSearch(int arr[], int target) {
		
		for (int index = 0; index < arr.length; index++) {
			
			if (arr[index] == target) {
				return index;
			}
		}
		
		return -1;
		
		
	}

}
