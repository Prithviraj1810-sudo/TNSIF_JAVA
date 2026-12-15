package org.tnsif.cg.c2tc.oops;



class PaymentMethod
{
	void makePayment()
	{
		System.out.println("Processing payment");
	}
}
class CreditCard extends PaymentMethod
{
	void swipeCard()
	{
		System.out.println("Swiping the card");
	}
}
class Paypal extends PaymentMethod
{
	void loginToPaypal()
	{
		System.out.println("Logging into paypal");
	}
}


public class InstanceOf2 {
	public static void main(String[] args) {
		PaymentMethod payment=new PaymentMethod();
		
		payment=new Paypal();
		
		if(payment instanceof CreditCard)
		{
			CreditCard cc=(CreditCard)payment;
			cc.swipeCard();
		}
		else if(payment instanceof Paypal)
		{
			Paypal pp=(Paypal)payment;
			pp.loginToPaypal();
			
	}
		
	}

}
