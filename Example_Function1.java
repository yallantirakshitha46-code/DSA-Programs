package com.basic.DSA.Java8Stream;

@FunctionalInterface
interface Calculator
{
	public int add(int a,int b);
}
class NormalClass implements Calculator
{
	@Override
	public int add(int a,int b)
	{
		return a+b;
	}
}
public class Example_Function1
{
	public static void main(String[] args)
	{
		Calculator c1=(a,b)->a+b;
		System.out.println(c1.add(10, 30));
		Calculator innercls=new Calculator()
				{
			@Override
			public int add(int a,int b)
			{
				return a+b;
			}
				};
				int result=c1.add(12,89);
				System.out.println(result);
	}
}

