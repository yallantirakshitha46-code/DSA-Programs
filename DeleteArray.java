package com.basic.DSA.Arrays;

import java.util.Arrays;

public class DeleteArray {
	public static void main(String[] args)
	{
		int arr[]= {10,20,30,40,50};
		int pos=3;
		int newarr[]=new int[arr.length-1];
		for(int i=0;i<pos;i++)
		{
			newarr[i]=arr[i];
		}
		for(int i=pos;i<newarr.length;i++)
		{
			newarr[i]=arr[i+1];
		}
		System.out.println("-----New Array------");
		System.out.println(Arrays.toString(newarr));
	}
}
