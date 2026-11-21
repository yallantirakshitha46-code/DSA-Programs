package com.basic.DSA.Collections;

public class Example13_Palindrome {
	public static void checkPalind(String s)
	{
		int left=0;
		int right=s.length()-1;
		while(left<right)
		{
			if(s.charAt(left)!=s.charAt(right))
			{
				System.out.println("not palindrome");
				return;
			}
			left++;
			right--;
		}
		System.out.println("palindrome");
	}
	public static void main(String[] args) {
		String s="level";
		checkPalind(s);
	}

}
