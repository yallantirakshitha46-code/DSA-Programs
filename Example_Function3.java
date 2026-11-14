package com.basic.DSA.Java8Stream;

import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.function.Consumer;
class EmployeeDetails
{
	public EmployeeDetails(int empid, String empName, int age, double salary) {
		super();
		this.empid = empid;
		this.empName = empName;
		this.age = age;
		Salary = salary;
	}
	int empid;
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getSalary() {
		return Salary;
	}
	public void setSalary(double salary) {
		Salary = salary;
	}
	String empName;
	int age;
	double Salary;
}
public class Example_Function3
{
	public static void main(String[] args)
	{
		EmployeeDetails emp=new EmployeeDetails(123, "rakshi", 34, 23456);
//		age eligibility
		Predicate<EmployeeDetails> eligible=employee->employee.getAge()>=18;
		System.out.println("Employee eligible:"+eligible.test(emp));
		
//		annual salary
		Function<EmployeeDetails,Double> annualSalary=employee->employee.getSalary();
		System.out.println("annual salary: "+annualSalary.apply(emp));
		
//		print all employee details
		Consumer<EmployeeDetails> printDetails=employee->
		{
			System.out.println("Employee id: "+employee.getEmpid());
			System.out.println("Employee age: "+employee.getAge());
			System.out.println("Employee salary: "+employee.getSalary());
			System.out.println("Employee name: "+employee.getEmpName());
		};
		printDetails.accept(emp);
		
//		display default department
		Supplier<String> department=()->"IT DEPT";
		System.out.println("Department: "+department.get());
	}
}


