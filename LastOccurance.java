package com.basic.DSA.Arrays;

public class LastOccurance {
	public static int firstOccurance(int arr[],int target)
	{
		int left=0;
		int right=arr.length-1;
		int ans=-1;                       
		while(left<=right)
		{
			int mid=(left+right)/2;
			if(arr[mid]==target)
			{
				ans=mid;
				right=mid-1;
//				left=mid+1;
			}
			else if(arr[mid]<target)
			{
				left=mid+1;
			}
			else
			{
				right=mid-1;
			}
		}
		return ans;
	}
	public static int lastOccurance(int arr[],int target)
	{
		int left=0;
		int right=arr.length-1;
		int ans=-1;
		while(left<=right)
		{
			int mid=(left+right)/2;
			if(arr[mid]==target)
			{
				ans=mid;
				left=mid+1;
			}
			else if(arr[mid]<target)
			{
				left=mid+1;
			}
			else
			{
				right=mid-1;
			}
		}
		return ans;
	}
	public static int countOccurance(int arr[],int target)
	{
		int first=firstOccurance(arr,target);
		if(first==-1)
		{
			return 0;
		}
		int last=lastOccurance(arr,target);
		return last-first+1;
	}
	public static void main(String[] args)
	{
		int arr[]= {1,2,2,2,2,2,2,3,4};
		int target=2;
		int result=countOccurance(arr,target);
		System.out.println("count is: "+result);
	}
}
