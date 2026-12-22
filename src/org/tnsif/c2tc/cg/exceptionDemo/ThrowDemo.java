package org.tnsif.c2tc.cg.exceptionDemo;
import java.io.*;

public class ThrowDemo {
	
	
	public static void main(String[] args) {
		int age = 15;
		if(age<18) {
			throw new ArithmeticException("You are not eligble");
		}
		else {
			System.out.println("you are eligible");
		}
	}

}
