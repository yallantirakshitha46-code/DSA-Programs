package com.basic.DSA.Inheritance;

abstract class Payments
{
	String transid;
	String cusName;
	public Payments(String transid,String cusName)
	{
		this.transid=transid;
		this.cusName=cusName;
	}
	public abstract void pay(double amount);
}
class UPIs extends Payments
{
	public UPIs(String transid,String cusName)
	{
		super(transid,cusName);
	}
	@Override
	public void pay(double amount)
	{
		System.out.println("transaction id: "+transid);
		System.out.println("customer name: "+cusName);
		System.out.println("paying upi: "+amount);
	}
}
public class Inheritance2
{
	public static void main(String[] args)
	{
		Payments payment=new UPIs("chinnu","rakshi");
		payment.pay(3456);
	}
}

