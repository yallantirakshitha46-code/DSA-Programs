package com.basic.DSA.Collections;

import java.util.ArrayList;
class Employeeee
{
	private int empid;
	public Employeeee(int empid, String empname) {
		super();
		this.empid = empid;
		this.empname = empname;
	}
	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empname=" + empname + "]";
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	private String empname;
}
public class Example3
{
	public static void main(String[] args)
	{
		ArrayList<Employeeee> e1=new ArrayList<>();
		e1.add(new Employeeee(123,"dosa"));
		e1.add(new Employeeee(234,"idly"));
		e1.add(new Employeeee(345,"bonda"));
		e1.add(new Employeeee(456,"vada"));
		e1.add(new Employeeee(567,"egg dosa"));
		for(Employeeee emp:e1)
		{
			if(emp.getEmpid()==456)
			{
				System.out.println(emp.getEmpname());
			}
		}
	}
}


