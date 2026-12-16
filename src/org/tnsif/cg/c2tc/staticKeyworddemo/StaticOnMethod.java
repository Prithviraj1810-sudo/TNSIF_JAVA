package org.tnsif.cg.c2tc.staticKeyworddemo;

class BillUtil {
	static double calculateGst(double amount,double gstPercent) {
		return amount*gstPercent/100;
	}
	static double getTotal(double amount, double gstPercent) {
		return amount + calculateGst(amount,gstPercent);
	}
}


public class StaticOnMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Item 1 GST :" + BillUtil.calculateGst(1000, 18));
		System.out.println("Item 1 total :" + BillUtil.getTotal(1000, 18));
		
		System.out.println("Item 2 GST :" + BillUtil.calculateGst(2000, 20));
		System.out.println("Item 2 total :" + BillUtil.getTotal(1000, 20));
	}

}
