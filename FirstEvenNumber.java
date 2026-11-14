package com.basic.DSA.Arrays;

public class FirstEvenNumber {
	public static void main(String[] args)                        /*-----------First even number in arr-----------*/
	{
		int arr[]= {33,87,47,19,34,93};
		for(int num:arr)
		{
			if(num%2==0)
			{
				System.out.println("first even number: "+num);
				break;
			}
		}
	}
}
