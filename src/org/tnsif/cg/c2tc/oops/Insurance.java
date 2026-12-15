package org.tnsif.cg.c2tc.oops;

class InsuranceC {
	int s = 100;
	
	void policy() {
		System.out.println("insured");
		}
}
class PolicyA extends InsuranceC {
	String policy = "Policy renewed";
	
	void policy() {
		super.policy();
		System.out.println("policy renewed");
	}
}

public class Insurance {
	public static void main(String[] args) {
		PolicyA p = new PolicyA();
		p.policy();
	}

}
