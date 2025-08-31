package com.searching;

public class FloorOfNumber {
	
public static void main(String args[]) {
		
		int arr[] = {2,3,5,9,14,16,18};
		int target = 12;
		
		int floor = floor(arr, target);
		System.out.println(floor);
	}
	
	static int floor(int arr[], int target) {
		
		//if target is less than smallest element in an array
		if (target < arr[0]) {
			return -1;
		}
		
		int start = 0;
		int end = arr.length - 1;
		
		while (start <= end) {
			
			int mid = start + (end - start) / 2;
			
			if (target < arr[mid]) {
				end = mid - 1;
			}
			else if (target > arr[mid]) {
				start = mid + 1;
			}
			else
			{
				return mid;
			}
		}
		
		return end;
	}


}
