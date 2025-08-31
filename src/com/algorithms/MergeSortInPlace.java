package com.algorithms;

import java.util.Arrays;

public class MergeSortInPlace {

	public static void main(String[] args) {
		
		int arr[] = {2, 5, 3, 4, 1};
		int start = 0;
		int end = arr.length;
		mergeSortInPlace(arr, start, end);
		
		System.out.println(Arrays.toString(arr));
	}

	private static void mergeSortInPlace(int arr[], int start, int end) {
		
		if (end - start == 1) {
			return ;
		}
		
		int mid = (start + end) / 2;
		
		mergeSortInPlace(arr, start, mid);
		mergeSortInPlace(arr, mid, end);
		
		mergeInPlace(arr, start, mid, end);
	}
	
	private static void mergeInPlace(int arr[], int start, int mid, int end) {
		
		int mergeArr[] = new int[end - start];
		int i=start; 
		int j=mid;
		int k=0;
		
		while (i < mid && j < end) {
			
			if (arr[i] < arr[j]) {
				mergeArr[k++] = arr[i++];
			}
			else {
				mergeArr[k++] = arr[j++];
			}
		}
		
		while (i < mid) {
			mergeArr[k++] = arr[i++];
		}
		
		while (j < end) {
			mergeArr[k++] = arr[j++];
		}
		
		for (int l=0; l<mergeArr.length; l++) {
			arr[start + l] = mergeArr[l];
		}
	}
}
