package com.array;

public class Test6 {
	public static int findElement(int [] arr,int val) {
		for(int i=0;i<arr.length ; i++) {
			if(arr[i]==val) {
				return i;
			}
		
		}
		return -1;

	}

	public static void main(String[] args) {
		int [] arr = {1,3,2,6,8,9,34,23};
		int val = 34;
		System.out.println(findElement(arr,val));
	}

}
