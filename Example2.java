package com.basic.DSA.Java8Stream;

interface Left
{
	default void sleep()
	{
		System.out.println("sleep left direction");
	}
}
interface Right
{
	default void sleep()
	{
		System.out.println("sleep right direction");
	}
}
public class Example2 implements Left,Right
{
	@Override
	public void sleep()
	{
		Left.super.sleep();
		Right.super.sleep();
		System.out.println("i can sleep my own direction");
	}
	public static void main(String[] args)
	{
		Example2 pd=new Example2();
		pd.sleep();
	}
}

