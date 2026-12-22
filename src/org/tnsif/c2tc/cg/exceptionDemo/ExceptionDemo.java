package org.tnsif.c2tc.cg.exceptionDemo;

public class ExceptionDemo {
	public static void main(String[] args) {
		int number1 = 50/5;
		System.out.println(number1);
		try {
			int number2 = 50/0;
			System.out.println(number2);
		}catch(Exception e) {
			System.out.println(e);
		}
		int number3 = 50/25;
		System.out.println(number3);
	}
}
