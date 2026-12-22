package org.tnsif.c2tc.cg.exceptionDemo;
import java.io.*;
import java.io.BufferedReader;

public class Throws {
	public static void main(String[] args) throws Exception {
		try {
			BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\prith\\Downloads\\demo.txt"));
			String data =" ";
			while((data=br.readLine())!=null)
			{
				System.out.println(data);
			}
		} catch (Exception e) {
			System.out.println("Exception");
		}
	}
}
