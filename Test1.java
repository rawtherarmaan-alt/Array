package com.array;

import java.util.Arrays;

class ArrayUtil{
	private int size;
	private int[] arr;//null
	
	ArrayUtil(int size){
		this.size = size;//5
		this.arr = new int[this.size];//arr = new int[5];
		for(int i=0; i<this.arr.length;i++) {
			this.arr[i] = -1;
		}
		System.out.println(Arrays.toString(this.arr));
	}
	private boolean isValidPosition(int indexPosition) {
		   if(indexPosition >=0 && indexPosition < this.size) return true;
		   return false;
}
	
	//O(1) = constant
	public void insertElement(int indexPosition,int data) {
		if(!isValidPosition(indexPosition)) {
			System.out.println("invalid position.Can't perform insert operation");
			return;
		}
		if(this.arr[indexPosition]!=-1) {
			System.out.println("Position is not empty");
			return;
		}
		this.arr[indexPosition] = data;
		System.out.println("Element added at index :" +indexPosition);
	}
	
	   
	public void getElementByIndex (int indexPosition) {
		
		if(!isValidPosition(indexPosition)) {
			System.out.println("invalid position.Can't perform insert operation");
			return;
		}
		if(this.arr[indexPosition]==-1) {
			System.out.println("Position is  empty");
			return;
		}
		System.out.println("Element at given position :"+this.arr[indexPosition]);
		
	}
	public void getElement() {
		System.out.println(Arrays.toString(this.arr));
	}
	
	public void updatedElement(int indexPosition, int updatedData) {
		if(!isValidPosition(indexPosition)) {
			System.out.println("invalid position.Can't perform insert operation");
			return;
		}
		if(this.arr[indexPosition]==-1) {
			System.out.println("Position is empty.Can't update");
			return;
		}
		this.arr[indexPosition] = updatedData;
		System.out.println("Data updated.");
	}
	
	public void deleteElement(int indexPosition) {
		if(!isValidPosition(indexPosition)) {
			System.out.println("invalid position.Can't perform insert operation");
			return;
		}
		if(this.arr[indexPosition]==-1) {
			System.out.println("Position is empty.Can't delete");
			return;
		}
		this.arr[indexPosition] = -1;
		System.out.println("Element deleted");
		
	}
	
   }



public class Test1 {

	public static void main(String[] args) {
		ArrayUtil obj = new ArrayUtil(5);
		obj.insertElement(0,10);
		obj.getElementByIndex(0);
		obj.insertElement(1,21);
		obj.insertElement(2,31);
		obj.insertElement(3,41);
		
		obj.getElement();
		obj.updatedElement(1, 100);
		obj.getElement();
		obj.deleteElement(2);
		obj.getElement();
		
		
		
	}

}
