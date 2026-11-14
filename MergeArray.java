package com.basic.DSA.Arrays;

public class MergeArray {
	public static void main(String[] args)
	{
		int a[]= {10,20,30,40,50,60};
		int b[]= {40,50,60,70};
		int result[]=new int[a.length+b.length];
		for(int i=0;i<a.length;i++)
		{
			result[i]=a[i];
		}
		for(int i=0;i<b.length;i++)
		{
			result[a.length+i]=b[i];
		}
		for(int x:result)
		{
			System.out.println(x+" ");
		}
	}
}
