package org.tnsif.cg.c2tc.oops;

class ShopBill {
	private double quantity;
	double calculateBill(double price) {
		return price;
	}
	double calculateBill(double price, int quality) {
		return price*quantity;
	}
	double calculateBill(double price ,int quality,double discountpercent) {
		double total = price*quantity;
		return total-(total-discountpercent/100);
	}
}
public class Overloading {
	public static void main(String[] args) {
		ShopBill sb = new ShopBill();
		System.out.println("Single item bill: "+ sb.calculateBill(100));
		System.out.println("Bill for 3 items: " + sb.calculateBill(100, 3));
		System.out.println("Bill with 10% discount: " + sb.calculateBill(100, 4, 10));
	}

}
