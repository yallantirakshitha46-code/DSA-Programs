package com.basic.DSA.Arrays;

public class MissingElements {
	public static void main(String[] args)                /*--------missing element in array----------*/
	{
		int arr[]= {0,1,3,4,5};
		int n=arr.length;
		int expectedSum=0;
		for(int i=0;i<=n;i++)
		{
			expectedSum=expectedSum+i; 
		}
		int actualSum=0;
		for(int x:arr)
		{
			actualSum=actualSum+x;
		}
		int missingElement=expectedSum-actualSum;
		System.out.println("missing element: "+missingElement);
	}
}
