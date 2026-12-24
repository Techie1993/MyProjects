package com.jtc.practice;


final class Bank{
	
	private String name;
	private int a;
	
	public Bank(String name, int a) {
		super();
		this.name = name;
		this.a = a;
	}

	public String getName() {
		return name;
	}

	public int getA() {
		return a;
	}

	@Override
	public String toString() {
		return "Bank [name=" + name + ", a=" + a + "]";
	}	
}
public class Immutable {

	public static void main(String[] args) {
		
		Bank B1=new Bank("Akshay",10);
		System.out.println(B1);
		
		
		
		
		
		
		
		
		
		
		

	}
}
