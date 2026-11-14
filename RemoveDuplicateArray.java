package com.basic.DSA.Arrays;

public class RemoveDuplicateArray {
	public static void main(String[] args)                 /*---------remove duplicate elements in array------*/
	{
		int arr[]= {1,1,2,2,3,4,4};
		int uniqueIndex=0;
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]!=arr[uniqueIndex])
			{
				uniqueIndex++;
				arr[uniqueIndex]=arr[i];
			}
		}
		System.out.println("unique elements");
		for(int i=0;i<=uniqueIndex;i++)
		{
			System.out.println(arr[i]+" ");
		}
	}

}
