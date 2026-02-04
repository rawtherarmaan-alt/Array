package com.array;

public class Test12 {
	public static void diagonalElement(int[][] arr) {
		int primarydiagonalSum = 0;
		int secondarydiagonalSum = 0;
		
		for(int i=0; i<arr.length;i++) {
			for (int j=0; j<arr[i].length;j++) {
				if(i==j) {
					primarydiagonalSum += arr[i][j];
				}
				if((i+j)==(arr.length-1)) {
					secondarydiagonalSum +=arr[i][j];
				}
			}
		}
		System.out.println("primary diagonal elements sum ="+primarydiagonalSum);
		System.out.println("primary diagonal elements sum ="+secondarydiagonalSum);
	}

	public static void main(String[] args) {
		int[][] arr = {{11,12,13},{3,23,46},{43,91,67}};
		diagonalElement(arr);
	}

}
