package com.jtc.practice;

public class Append {

	public static void main(String[] args) {
		
		
		String data="aKsHaY";
		
		
		StringBuilder SB=new StringBuilder();
		
		for(int i=0;i<=data.length()-1;i++) {
			
			char ch=data.charAt(i);
			
			if(Character.isLowerCase(ch)) {
				SB.append(Character.isUpperCase(ch));
			}
			
			if(Character.isUpperCase(ch)) {
				SB.append(Character.isLowerCase(ch));
			}
			
			
		}
		
		System.out.println(SB);
		
		System.out.println("Counting\n");
		
		String info="ABC!@#123474";
		
		int digits=0;  int alpha=0;  int spec=0;
		
		
		for(int i=0;i<=info.length()-1;i++) {
			char ch=info.charAt(i);
			
			if(Character.isAlphabetic(ch)) {
				alpha++;
			}else if(Character.isDigit(ch)) {
				digits++;
			}else {
				spec++;
			}
		}
		
		System.out.println("Digits is:"+digits);
		System.out.println("Alphabets are:"+alpha);
		System.out.println("Special character is:"+spec);
		
	
	}
}
