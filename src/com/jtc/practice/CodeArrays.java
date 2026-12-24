package com.jtc.practice;

public class CodeArrays {

	public static void main(String[] args) {
		
		
		
		int Data[]= {1,2,3,4,5};
		int tar=5;
		
		
		for(int i=0;i<=Data.length-1;i++) {
			for(int k=i+1;k<=Data.length-1;k++) {
				if(Data[i]+Data[k]==tar) {
					System.out.println(Data[i]+"-"+Data[k]);
				}
			}
		}
		
		System.out.println("New Code");
		
		
		
		
		
		
		
		
		
	}
}
