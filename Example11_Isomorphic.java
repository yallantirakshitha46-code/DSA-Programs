package com.basic.DSA.Collections;

import java.util.HashMap;
import java.util.Map;

public class Example11_Isomorphic {

	public static boolean isIsomorphic(String s,String t)
	{
		if(s.length()!=t.length())
		{
			return false;
		}
		Map<Character,Character> mapSt=new HashMap();
		Map<Character,Character> mapTs=new HashMap();
		for(int i=0;i<s.length();i++)
		{
			char ch1=s.charAt(i);
			char ch2=t.charAt(i);
			if(mapSt.containsKey(ch1))
			{
				if(mapSt.get(ch1) != ch2)
				{
					return false;
				}
			}
			else
			{
				mapSt.put(ch1, ch2);
			}
			if(mapTs.containsKey(ch2))
			{
				if(mapTs.get(ch2) != ch1)
				{
					return false;
				}
			}
			else
			{
				mapTs.put(ch2, ch1);
			}
		}
		return true;
	}
	public static void main(String[] args)
	{
		String s="egg";
		String t="doo";
		System.out.println(isIsomorphic(s,t));
	}

}
