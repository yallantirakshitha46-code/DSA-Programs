package com.basic.DSA.Java8Stream;

import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.Date;
import java.util.function.Consumer;

public class Example_Function2
{
	public static void main(String[] args)
	{
		Predicate<Integer> p=i->i%2==0;
		System.out.println(p.test(23));
		System.out.println(p.test(66));
		System.out.println(p.test(24));
		String[] names= {"bahubali","devasena","kattapa","prabhas"};
		Predicate<String> p1=s->s.length()>6;
		for(String str:names)
		{
			if(p1.test(str))
			{
				System.out.println(str);
			}
		}
		
//		function:input,output type
		Function<Integer,Integer> f=i->i*i;
		System.out.println(f.apply(2));
		System.out.println(f.apply(12));
		System.out.println(f.apply(22));
		
		Function<String,Integer> f1=st->st.length();
		System.out.println(f1.apply("srinu"));
		System.out.println(f1.apply("rakshi"));
		System.out.println(f1.apply("dileep"));
		
		Function<String,String> f2=ss->ss.toUpperCase();
		System.out.println(f2.apply("chinnu"));
		System.out.println(f2.apply("ammu"));
		System.out.println(f2.apply("chellam"));
		
//		consumer: print data without taking input
		Consumer<String> c=a->System.out.println(a);
		c.accept("satya");
		c.accept("keerthi");
		
//		supplier: will Supplier<T> only object
		Supplier<Date> s=()->new Date();
		System.out.println(s.get());
		Supplier<String> tt=()->
		{
			String otp="";
			for(int i=0;i<6;i++)
			{
				otp=otp+(int)(Math.random()*10);
			}
			return otp;
		};
		System.out.println(tt.get());
	}
}

