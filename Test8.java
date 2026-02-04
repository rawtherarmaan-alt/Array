package com.array;

public class Test8 {
	public static void possiblities(int[] arr,int sum) {
		for(int i=0; i<arr.length-1; i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i]+arr[j]==sum) {
					System.out.println("("+arr[i]+","+arr[j]+")");
				}
			}		
		}
		
	}

	public static void main(String[] args) {
		int [] arr = {1,3,2,6,9,8,7};
		int sum = 10;
		possiblities(arr, sum);
	}

}
