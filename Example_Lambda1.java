package com.basic.DSA.Java8Stream;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.List;
public class Example_Lambda1
{
	public static void main(String[] args)
	{
		ArrayList<Integer> a1=new ArrayList<>();
		a1.add(56);
		a1.add(35);
		a1.add(48);
		a1.add(63);
		a1.add(29);
		a1.add(93);
		a1.add(15);
		a1.add(40);
		a1.add(37);
		a1.add(68);
		System.out.println(a1);
//		even number
		List<Integer> evenNumbers=a1.stream().filter(i -> i % 2 ==0).collect(Collectors.toList());
		System.out.println("even numbers: "+evenNumbers);
//		update the marks
		List<Integer> updatedMarks=a1.stream().map(i -> i + 5).collect(Collectors.toList());
		System.out.println("updated marks: "+updatedMarks);
//		failed students
		long failedStudents=a1.stream().filter(i -> i > 35).count();
		System.out.println("failed students: "+failedStudents);
//		distinct data
		a1.stream().distinct().forEach(System.out::println);
//		print only first 3 marks
		List<Integer> firstThree=a1.stream().limit(3).collect(Collectors.toList());
		System.out.println("first three: "+firstThree);
//		skip first 3 values
		List<Integer> afterThree=a1.stream().skip(3).collect(Collectors.toList());
		System.out.println("after three: "+afterThree);
//		sorted order
		List<Integer> sortedData=a1.stream().sorted().collect(Collectors.toList());
		System.out.println("sorted data: "+sortedData);
		List<Integer> customSort=a1.stream().sorted((i1,i2) -> (i1<i2)?1 : (i1>i2)?-1:0).collect(Collectors.toList());
		System.out.println("custom sorted: "+customSort);
	}
}


