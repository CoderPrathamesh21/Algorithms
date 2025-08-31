package com.searching;

public class SearchString {
	
	public static void main(String args[]) {
		
		String str = "Prathamesh";
		char ch = 'm';
		
		int ans = searchString(str, ch);
		System.out.println(ans);
	}
	
	static int searchString(String str, char ch) {
		
		for (int index = 0; index < str.length(); index++) {
			if (str.charAt(index) == ch) {
				return index;
			}
		}
		return -1;
	}

}
