package com.jtc.practice;

import java.util.ArrayList;

class Student{
	
	int sid;
	String sname;
	
	public Student(int sid, String sname) {
		super();
		this.sid = sid;
		this.sname = sname;
	}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + "]";
	}
}

public class Rules {

	public static void main(String[] args) {
		
		Student S1=new Student(1,"Sam");
		Student S2=new Student(1,"Sam");
		
		System.out.println(S1.equals(S1));
		System.out.println(S1.equals(null));
		
		
		
		
		

	}
}
