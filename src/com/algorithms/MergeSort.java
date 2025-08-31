package com.algorithms;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {
		
		int arr[] = {12, 9, 15, 7, 3, 11, 4};
		
		System.out.println(Arrays.toString(mergeSort(arr)));
	}
	
	private static int[] mergeSort(int arr[]) {
		
		if (arr.length == 1) {
			return arr;
		}
		
		int mid = arr.length / 2;
		
		int left[] = mergeSort(Arrays.copyOfRange(arr, 0, mid));
		int right[] = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));
		
		return merge(left, right);
	}
	
	private static int[] merge(int first[], int second[]) {
		
		int mergeArr[] = new int[first.length + second.length];
		int i=0, j=0, k=0;
		
		while (i < first.length && j < second.length) {
			
			if (first[i] < second[j]) {
				mergeArr[k++] = first[i++];
			}
			else {
				mergeArr[k++] = second[j++];
			}
		}
		
		while (i < first.length) {
			mergeArr[k++] = first[i++];
		}
		
		while (j < second.length) {
			mergeArr[k++] = second[j++];
		}
		
		return mergeArr;
	}

}
