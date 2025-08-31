package com.searching;

public class OrderAgnosticBS {
	
	
	public static void main(String args[]) {
		
		int arr1[] = {-2, 0, 4, 17, 29, 33,41};
		int arr[] = {39, 28, 16, 9, 5, 3, 1};
		
		int target = 28;
		
		int ans = orderAgnosticBS(arr, target);
		
		System.out.println(ans);
	}
	
	static int orderAgnosticBS(int arr[], int target) {
		
		int start = 0;
		int end = arr.length - 1;
		
		boolean isAsc = arr[start] < arr[end];
		
		while (start <= end) {
			
			int mid = start + (end - start) / 2;
			
			if (arr[mid] == target) {
				return mid;
			}
			
			if(isAsc) {
				if (target > arr[mid]) {
					start = mid + 1;
				}
				else {
					end = mid - 1;
				}		
			} 
			else {
				if (target > arr[mid]) {
					end = mid - 1;
				}
				else {
					start = mid + 1;
				}
			}
		}
		
		return -1;
	}
			
}
