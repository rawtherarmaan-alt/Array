package com.array;

import java.util.Arrays;

public class Test10 {
	public static int[] Clock(int[] arr,int k) {
		int counter=0;
		
		while(counter<k) {
			int temp = arr[arr.length-1];
			for(int i = arr.length-1;i>0;i--) {
				arr[i] = arr[i-1];
			}
			arr[0]=temp;
			counter++;
		}
		return arr;
	}

	public static void main(String[] args) {
		int [] arr = {1,2,3,4,5}; // 3,4,5,1,2
		int k=3;
		
		System.out.println(Arrays.toString(Clock(arr,k)));
	}

}
