package com.jtc.practice;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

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
		
		System.out.println("Character Repeated\n");
		
		String lang="java";
		
		Map<Character, Long>Repeated=lang.chars().mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		
		System.out.println(Repeated);
		
		System.out.println("Palindrome\n");
		
		String word="level55";
		
		boolean check=word.equals(new StringBuilder(word).reverse().toString());
		
		System.out.println(check);
		
		
		
		
		
		
	}
}
