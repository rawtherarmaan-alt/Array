package com.array;

public class Test3 {
	public static void prime(int a) {
		if(a<=1) {
			System.out.println("not a prime number");
		     return;
		}
		for(int i=2; i<a; i++) {
			if(a%i==0) {
				System.out.println("its not a prime number");
			return;
			}
		}
		System.out.println("its a prime number");
	}
	

	public static void main(String[] args) {
		Test3.prime(17);
	}

}
