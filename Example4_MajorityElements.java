package com.basic.DSA.Collections;

import java.util.Map;
import java.util.HashMap;

public class Example4_MajorityElements {

	public static void main(String[] args) {
		int arr[]= {2,2,1,1,2,2,2};
		Map<Integer,Integer> map=new HashMap();
		for(int num:arr)
		{
			map.put(num, map.getOrDefault(num, 0)+1);
		}
		for(int key:map.keySet())
		{
			if(map.get(key)>arr.length/2)
			{
				System.out.println("majority: "+key);
			}
		}
	}

}
