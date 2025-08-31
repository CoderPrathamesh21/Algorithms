package com.searching;

public class SearchInRange {
	
	public static void main(String args[]) {
		
		int arr[] = {11, 23, 35, 7, 15, 42, 27, 4};
		
		int target = 35;
		
		int ans = searchInRange(arr, target, 1, 5);
		System.out.println(ans);
		
	}
	
	static int searchInRange(int arr[], int target, int start, int end) {
		
		for (int index = start; index <= end; index++) {
			
			if (arr[index] == target) {
				return index;
			}
		}
		
		return -1;
	}

}
