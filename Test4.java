package com.array;

public class Test4 {
	public static int maxElement(int[] arr) {
		int maxElement = arr[0];
		for(int i=1;i<arr.length;i++) {
			if(maxElement < arr[i]) {
				maxElement = arr[i];
			}
		}
		return maxElement;
	}

	public static void main(String[] args) {
		int [] arr = {4,1,6,8,2,9};
		System.out.println(maxElement(arr));
	}

}
