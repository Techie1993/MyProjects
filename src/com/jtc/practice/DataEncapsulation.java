package com.jtc.practice;



class RBI{
	
	int bal=5000;

	@Override
	public String toString() {
		return "RBI [bal=" + bal + "]";
	}
}

class SBI extends RBI{
	
	public void Show() {
		System.out.println("Bank Balance:"+bal);
	}	
}

public class DataEncapsulation {

	public static void main(String[] args) {
		
		RBI R1=new RBI();
		System.out.println(R1.bal);
		
		System.out.println("\n");
		
		SBI S1=new SBI();
		S1.Show();
		
		
		
		
		
	}
}
