package com.basic.DSA.Collections;

import java.util.Arrays;

public class MergeSort {
	public static void mergeSort(int arr[],int numOfElement)
	{
//		base condition
		if(numOfElement < 2)
		{
			return;
		}
		int mid=numOfElement/2;
//		leftArr right array
		int leftArr[]=new int[mid];
		int rightArr[]=new int[numOfElement-mid];
//		shift all elements to left array
		for(int i=0;i<mid;i++)
		{
			leftArr[i]=arr[i];
		}
		for(int i=mid;i<numOfElement;i++)
		{
			rightArr[i-mid]=arr[i];
		}
//		left array
		mergeSort(leftArr,mid);
//		right array
		mergeSort(rightArr, numOfElement-mid);
		merge(arr,leftArr,rightArr,mid,numOfElement-mid);
	}
	private static void merge(int[] arr, int[] leftArr, int[] rightArr, int left, int right) 
	{
		int k=0,i=0,j=0;
		while(i<left && j<right)
		{
			if(leftArr[i]<=rightArr[j])
			{
				arr[k++]=leftArr[i++];
			}
			else
			{
				arr[k++]=rightArr[j++];
			}
		}
//		insert directly left array
		while(i<left)
		{
			arr[k++]=leftArr[i++];
		}
//		insert directly right array
		while(j<right)
		{
			arr[k++]=rightArr[j++];
		}
	}
	public static void main(String[] args) {
		int arr[]= {9,2,5,6,8,1,7,3,4};
		mergeSort(arr, 9);
		System.out.println(Arrays.toString(arr));
	}

}
