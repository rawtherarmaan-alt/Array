package com.array;

import java.util.Arrays;

public class Test9 {
	public static int[] mooveZero(int[] arr) {
		int[] temp = new int[arr.length];
		int currentIndex=0;
		for(int i=0; i<arr.length;i++) {
			if(arr[i]!=0) {
				temp[currentIndex] = arr[i];
				currentIndex++;
			}
		}
		while(currentIndex < arr.length) {
			temp[currentIndex] = 0;
			currentIndex++;
		}
		for (int i=0; i<arr.length;i++) {
			arr[i] = temp[i];
		}
		return arr;
	}

	public static void main(String[] args) {
		int[] arr = {1,0,3,4,0,2,6,0,4,0};
		System.out.println(Arrays.toString(mooveZero(arr)));
	}

}
