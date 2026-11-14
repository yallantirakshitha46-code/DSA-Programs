package com.basic.DSA.Arrays;

import java.util.Arrays;
import java.util.List;

public class FoundNameArray {
	public static void main(String[] args)                    /*-----------found name in array-----------*/                
	{
		List<String> l1=Arrays.asList("pen","paper","pencil","book");
		String target="book";
		for(int i=0;i<l1.size();i++)
		{
			if(l1.get(i).equals(target))
			{
				System.out.println("element found: "+i);
				return;
			}
		}
		System.out.println("not found...");
	}
}
