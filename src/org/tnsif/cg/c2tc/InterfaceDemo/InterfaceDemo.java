package org.tnsif.cg.c2tc.InterfaceDemo;

public interface InterfaceDemo {
	void method();
	 int method2();
	 int x = 2;
}

class Demo1 implements InterfaceDemo {
	
	public void method() {
		System.out.println("hello world");
		}
	
	public int method2() {
		return 2;
	}
}



