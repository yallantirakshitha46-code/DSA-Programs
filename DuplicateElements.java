package com.basic.DSA.Arrays;

public class DuplicateElements {
	public static void main(String[] args)                /*-----------duplicate elements of array-----------*/
	{
		int arr[]= {10,20,30,40,20,50};
		boolean found=false;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println("duplicate: "+arr[i]);
					found=true;
					break;
				}
			}
			if(found)
			{
				break;
			}
		}
		if(!found)
		{
			System.out.println("no duplicate elements");
		}
	}
}
