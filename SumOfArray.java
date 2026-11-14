package com.basic.DSA.Arrays;

public class SumOfArray {
	public static void main(String[] args)
	{
		int arr[]= {10,20,30,40,50};
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
		}
		System.out.println("sum: "+sum);
		double avg=(double)sum/arr.length;
		System.out.println("avg: "+avg);
	}
}
