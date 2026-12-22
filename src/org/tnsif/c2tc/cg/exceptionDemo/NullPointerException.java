package org.tnsif.c2tc.cg.exceptionDemo;

public class NullPointerException {
	public static void main(String[] args) {
		try {
		String str = null;
		System.out.println(str.length());
		}catch(Exception e) {
			System.out.println( "May be Nullpointer Exception");
		}
	}

}
