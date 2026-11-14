package com.basic.DSA.Arrays;

public class CompareArray {
	public static void main(String[] args)
	{
		int a[]= {10,20,30,40,50,60};
		int b[]= {10,20,30,40,50};
		boolean equal=true;
		if(a.length!=b.length)
		{
			equal=false;
		}
		else
		{
			for(int i=0;i<a.length;i++)
			{
				if(a[i]!=b[i])
				{
					equal=false;
					break;
				}
			}
			
		}
		System.out.println("equals: "+equal);
	}
}
