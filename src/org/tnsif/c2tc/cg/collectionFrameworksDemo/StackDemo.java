package org.tnsif.c2tc.cg.collectionFrameworksDemo;
import java.util.*;

public class StackDemo {
	public static void main(String[] args) {
		Stack<String> s = new Stack();
		
		 s.push("Sandesh");
		s.push("Badri");
		s.push("Ironman");
		s.push("Captian America");
		System.out.println("stack is empty:" + s);
		while(!s.isEmpty()) {
			System.out.println(s.pop());
		}
	}

}
