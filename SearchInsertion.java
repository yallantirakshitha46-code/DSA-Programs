package com.basic.DSA.Arrays;

public class SearchInsertion {
	public static int searchInsertion(int arr[],int target)
	{
		int left=0;
		int right=arr.length-1;
		int ans=-1;
		while(left<=right)
		{
			int mid=(left+right)/2;
			if(arr[mid]>=target)
			{
				ans=mid;
				right=mid-1;
			}
			else
			{
				left=mid+1;
			}
		}
		return ans;
	}
	public static void main(String[] args)
	{
		int arr[]= {1,3,5,6};
		int target=3;
		int result=searchInsertion(arr,target);
		System.out.println("insert position: "+result);
	}
}
