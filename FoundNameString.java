package com.basic.DSA.Arrays;

public class FoundNameString {
	public static void main(String[] args)                      /*-----------found the name in string------------*/
	{
		String names[]= {"babu","chinnu","deva","sena"};
		String target="rakshi";
		boolean found=false;
		for(String name:names)
		{
			if(name.equals(target))
			{
				found=true;
				break;
			}
		}
		System.out.println(found ?"present ":"absent");
	}
}
