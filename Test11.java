package com.array;

public class Test11 {
	public static int maxElement(int[][] arr) {
		int maxElement = Integer.MIN_VALUE;
		for(int i=0; i<arr.length;i++) {
			for(int j=0; j<arr[i].length; j++) {
				if(maxElement<arr[i][j]) {
					maxElement = arr[i][j];
				}
			}
		}
		return maxElement;
	}

	public static void main(String[] args) {
		int[][] arr = {{11,12,13},{31,23,44},{48,91,67}};
		System.out.println(maxElement(arr));
		
	}

}
