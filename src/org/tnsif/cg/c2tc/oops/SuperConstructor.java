package org.tnsif.cg.c2tc.oops;

class Car {
	String category;
	Car(String category) {
		this.category = category;
	}
}

class Suv extends Car {
	String carName;
	
	Suv(String category,String carName) {
		super(category);
		this.carName = carName;
	}
	void carDetails() {
		System.out.println(category + carName);
	}
	
}



public class SuperConstructor {
	public static void main(String[] args) {
		Suv car =  new Suv("Bmw","X-series");
		car.carDetails();
	}

}
