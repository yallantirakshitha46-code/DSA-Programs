package com.basic.DSA.Inheritance;

class Payment
{
	public void pay(double amount)
	{
		System.out.println("general payment: "+amount);
	}
}
class Card extends Payment
{
	double discount;
	@Override
	public void pay(double amount)
	{
		System.out.println("payment done with card: "+amount);
	}
}
class UPI extends Payment
{
	double discount;
	@Override
	public void pay(double amount)
	{
		System.out.println("payment done with UPI: "+amount);
	}
}
public class Inheritance1
{
	public static void main(String[] args)
	{
		Payment payment;
		payment=new Card();
		payment.pay(2000);
		payment=new UPI();
		payment.pay(5000);
	}
}


