package com.basic.DSA.Arrays;

import java.util.Arrays;

public class InsertArray {
	public static void main(String[] args)
	{
		int arr[]= {20,30,40,50,60};
		int pos=3;
		int value=70;
		int newArr[]=new int[arr.length+1];
		for(int i=0;i<pos;i++)
		{
			newArr[i]=arr[i];
		}
//		insert at pos
		newArr[pos]=value;
//		copy remaining value into newArr
		for(int i=pos+1;i<newArr.length;i++)
		{
			newArr[i]=arr[i-1];
		}
		System.out.println("----------New Array------------");
		System.out.println(Arrays.toString(newArr));
	}
}
