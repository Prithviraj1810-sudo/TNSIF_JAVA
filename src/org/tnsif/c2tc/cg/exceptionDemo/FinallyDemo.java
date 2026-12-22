package org.tnsif.c2tc.cg.exceptionDemo;

public class FinallyDemo {
	public static void main(String[] args) {
		try {
			int data = 10/0;
		} catch(ArithmeticException e) {
			System.out.println(e);
		} finally {
			System.out.println("Finally bock will be excuted reagardlessly");
		}
	}

}
