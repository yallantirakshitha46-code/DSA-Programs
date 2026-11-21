package com.basic.DSA.Collections;

import java.util.HashMap;
import java.util.Map;

public class Example5{

	public static void main(String[] args) {
		Map<Integer,String> map=new HashMap();
		map.put(101, "bahubali");
		map.put(102, "devasena");
		map.put(103, "balla");
		map.put(104, "kalakeya");
		map.put(105, "rajyamatha");
		System.out.println("students details: "+map);
		map.put(106, "shivalingam");
		System.out.println("get based on key: "+map.get(104));
		System.out.println("get key: "+map.containsKey(101));
		System.out.println("get value: "+map.containsValue("bahubali"));
		System.out.println("get key value: "+map.getOrDefault(107, "no data"));
		for(Map.Entry<Integer, String> entry:map.entrySet())
		{
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
	}

}
