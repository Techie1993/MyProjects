package com.jtc.practice;

import java.util.List;

public class Repeating {

	public static void main(String[] args) {
		
		
		String comp="accenture";
		
		for(int i=0;i<=comp.length()-1;i++) {
			
			char ch=comp.charAt(i);
			
			if(comp.lastIndexOf(ch)!=comp.indexOf(ch)) {
				System.out.println(ch);
			}	
		}	
		
		System.out.println("\n");
		
		String Org="capgemini";
		
		List<Character>Vowels=Org.chars().mapToObj(c->(char)c)
				.filter(e->"aeiou".indexOf(e)>=1).toList();
		System.out.println(Vowels);
		
		System.out.println("Seperating conssnents\n");
		
		List<Character>Conso=Org.chars().mapToObj(c->(char)c)
				.filter(e->"aeiou".indexOf(e)<=-1).toList();
		System.out.println(Conso);
		
		System.out.println("\n");
		
		
		
		
		
		
		
		
	}
}
