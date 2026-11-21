package com.basic.DSA.Collections;

import java.util.HashMap;

public class Example8_Non_repeating {

	public static void main(String[] args) 
	{
		 String s = "ballala";
		 HashMap<Character, Integer> map = new HashMap<>();
	        // Count character frequency
	     for (char ch : s.toCharArray()) 
	     {
	    	 map.put(ch, map.getOrDefault(ch, 0) + 1);
	     }
	        // Find first non-repeating character
	     for (char ch : s.toCharArray()) 
	     {
	         if (map.get(ch) == 1) 
	         {
	              System.out.println(ch);
	              break;
	         }
	     }
	}

}
