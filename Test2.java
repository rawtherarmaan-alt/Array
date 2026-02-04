package com.array;

public class Test2 {
	public static int sumofelements(int[] arr) {
		int sum = 0;
		for(int i=0; i<arr.length; i++) {
			sum = sum+arr[i]; // 0 + arr[0]  =  0+1
		}
		return sum;
	}

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5};
		int result = sumofelements(arr);
		System.out.println(result);
	}

}
