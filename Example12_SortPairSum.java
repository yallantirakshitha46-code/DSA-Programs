package com.basic.DSA.Collections;

import java.util.Arrays;

public class Example12_SortPairSum 
{
	public static void pairsum(int arr[],int target)
	{
		Arrays.sort(arr);
		int left=0;
		int right=arr.length-1;
		while(left<right)
		{
			int sum=arr[left]+arr[right];
			if(sum==target)
			{
				System.out.println("pairs are: "+arr[left]+" "+arr[right]);
				left++;
				right--;
			}
			else if(sum<target)
			{
				left++;
			}
			else
			{
				right--;
			}
		}
	}
	public static void main(String[] args)
	{
		int arr[]= {8,2,5,1,7,4,3};
		int target=10;
		pairsum(arr,target);
	}
}
