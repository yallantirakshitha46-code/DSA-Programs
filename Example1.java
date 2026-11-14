package com.basic.DSA.Collections;

import java.util.ArrayList;

public class Example1 {
	public static void main(String[] args)
	{
		ArrayList a1=new ArrayList();
		a1.add("rakshi");
		a1.add("soma");
		a1.add("praksh");
		a1.add("keerthi");
		a1.add("suresh");
		a1.add(56);
		a1.add(true);
		a1.add(null);
		a1.add("srinu");
		System.out.println(a1.contains("keerthi"));
		System.out.println(a1.get(0));
		System.out.println(a1.isEmpty());
		System.out.println(a1.remove(5));
		ArrayList a2=new ArrayList();
		a2.add("rakshi");
		a2.add("srinu");
		a2.add("bahubali");
		a2.add("devasena");
		a1.addAll(a2);
		System.out.println(a1);
		a1.retainAll(a2);
		System.out.println(a1);
		a1.removeAll(a2);
		System.out.println(a1);
		
	}
}
