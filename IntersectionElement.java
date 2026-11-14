package com.basic.DSA.Arrays;

public class IntersectionElement {
	public static void main(String[] args)              /*-----------intersection of elements in two array------------*/
	{
		int a[]= {10,20,30,40,50};
		int b[]= {10,20,60,70,80};
		System.out.println("common elements");
		for(int i=0;i<a.length;i++) 
		{
			for(int j=0;j<b.length;j++)
			{
				if(a[i]==b[j])
				{
					System.out.println(a[i]);
					break;
				}
			}
		}
	}
}
