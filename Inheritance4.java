package com.basic.DSA.Inheritance;

class ParentFinal
{
	int age=56;
	public void getAge(int age)
	{
		this.age=++age;
		System.out.println("parent age is: "+this.age);
	}
}
public class Inheritance4 extends ParentFinal
{
	@Override
	public void getAge(int age)
	{
		this.age=--age;
		System.out.println("child age is: "+this.age);
	}
	public static void main(String[] args)
	{
		Inheritance4 cf=new Inheritance4();
		cf.getAge(60);
	}
}

