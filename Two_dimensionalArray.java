package com.array;

public class Two_dimensionalArray {
	public static void printMatrix(int[][] arr) {
		for(int i=0; i<arr.length; i++) {
			for(int j=0; j<arr[i].length; j++) {
				System.out.println(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		int[][] arr = {{11,12,13},{21,22,23},{31,32,33}};
		printMatrix(arr);
	}

}
