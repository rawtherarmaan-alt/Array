package com.array;

public class Test7 {
	public static boolean isSorted(int[] arr) {
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]>arr[i+1]) return false;
			//System.out.println(arr[i]);
			
		}
		//System.out.println(arr[i]);
		return true;
	}
	public static void main(String[] args) {
		int [] arr = {1,3,2,4,5,6};
		System.out.println(isSorted(arr));
	}

}
