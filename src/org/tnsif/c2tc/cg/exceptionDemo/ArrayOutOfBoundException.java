package org.tnsif.c2tc.cg.exceptionDemo;

public class ArrayOutOfBoundException {
	public static void main(String[] args) {
		int arr[] = new int [4];
		try {
			int a = arr[5];
			System.out.println(a);
		}catch(Exception e) {
			System.out.println("Out of bound Exception");
		}
	}

}
