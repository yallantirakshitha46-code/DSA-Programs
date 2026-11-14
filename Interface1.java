package com.basic.DSA.Inheritance;

interface SalaryCalculator
{
	abstract double calculateSalary();
}
class Developers implements SalaryCalculator
{
	double basic;
	public Developers(double basic)
	{
		this.basic=basic;
	}
	@Override
	public double calculateSalary()
	{
		return basic+20000;
	}
}
class Testers implements SalaryCalculator
{
	double basic;
	public Testers(double basic)
	{
		this.basic=basic;
	}
	@Override
	public double calculateSalary()
	{
		return basic+10000;
	}
}
class Freelancer implements SalaryCalculator
{
	int hour;
	int rate;
	public Freelancer(int hour,int rate)
	{
		this.hour=hour;
		this.rate=rate;
	}
	@Override
	public double calculateSalary()
	{
		return(rate*hour);
	}
}
public class Interface1
{
	public static void main(String[] args)
	{
		SalaryCalculator d1=new Developers(1200);
		System.out.println("developer: "+d1.calculateSalary());
		SalaryCalculator t1=new Testers(2500);
		System.out.println("tester: "+t1.calculateSalary());
		SalaryCalculator f1=new Freelancer(3,2500);
		System.out.println("freelancer:"+f1.calculateSalary());
	}
}
