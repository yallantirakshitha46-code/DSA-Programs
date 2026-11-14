package com.basic.DSA.Java8Stream;
class MyRunnable implements Runnable
{
	@Override
	public void run()
	{
		for(int i=0;i<=10;i++)
		{
			System.out.println("seetha thread");
		}
	}
}
public class Example_Threads
{
	public static void main(String[] args)
	{
	Runnable r1=()->
	{
		for(int i=0;i<=10;i++)
		{
			System.out.println("seetha thread");
		}
	};
	Thread t1=new Thread(r1);
	t1.start();
	for(int i=0;i<=10;i++)
	{
		System.out.println("rama thread");
	}
	}
}

