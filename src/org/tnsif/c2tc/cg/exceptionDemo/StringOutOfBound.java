package org.tnsif.c2tc.cg.exceptionDemo;

public class StringOutOfBound {

	public static void main(String[] args) {
		try {
		String str = "Hello";
		char ch = str.charAt(5);
		System.out.println(ch);
	} catch(Exception e) {
		System.out.println("String out of bound Exception");
	}
	}

}
