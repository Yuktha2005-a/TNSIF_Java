package com.tnsif.polymorphism;
class Payment{
	void makepayment() {
		System.out.println("processing payment");
	}
}
 class UPI extends Payment{
	@Override
	void makepayment() {
		System.out.println("processing through upi");
		
	}
}
class Creditcard extends Payment{
	@Override
	void makepayment() {
		System.out.println("processing through credit card");
	}
}
public class Methodoverriding{
	public static void main(String args[]) {
		Payment p;
		p=new UPI();
		p.makepayment();
		p=new Creditcard();
		p.makepayment();
	}
}
