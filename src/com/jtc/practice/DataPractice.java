package com.jtc.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DataPractice {

	public static void main(String[] args) {
		
		
		int Data[]= {1,-2,3,-4,5};
		
		int res[]=IntStream.concat(Arrays.stream(Data).filter(e->e>=0), 
				Arrays.stream(Data).filter(e->e<=0)).toArray();
		
		System.out.println(Arrays.toString(res));
		
		System.out.println("Seperating all zeros\n");
		
		int nums[]= {14,15,0,25,27,0,28};
		
		int result[]=IntStream.concat(Arrays.stream(nums).filter(e->e!=0), 
				Arrays.stream(nums).filter(e->e==0)).toArray();
		
		System.out.println(Arrays.toString(result));
		
		
		int numbers[]= {10,15,25,28,32};
		
		int max=numbers[0];
		
		for(int i=0;i<=numbers.length-1;i++) {
			if(numbers[i]>max) {
				max=numbers[i];
			}
		}
		
		System.out.println("Maximum is:"+max);
		
		System.out.println("Max lenght string\n");
		
		String comp[]= {"Delloite","CapG","Accenture","L & T","hcl"};
		
		 String maxstr=comp[0];
		 
		 for(int i=0;i<=comp.length-1;i++) {
			 if(comp[i].length()>maxstr.length()) {
				 maxstr=comp[i];
			 }
		 }
		
		 System.out.println(maxstr);
		
		
		System.out.println("Only Vowels\n");
		
		
		String Org="accenture";
		
		List<Character>Vow=Org.chars().mapToObj(c->(char)c)
				.filter(e->"aeiou".indexOf(e)>=0).toList();
		
		System.out.println(Vow);
		
		System.out.println("Print only repeated characters\n");
		
		String word="delloite";
		
		for(int i=0;i<=word.length()-1;i++) {
			
			char ch=word.charAt(i);
			
			if(word.lastIndexOf(ch)!=word.indexOf(ch)) {
				System.out.println(ch);
			}
		}
		
		System.out.println("Arrays\n");
		
		int Dataa[]= {1,4,7,8,9,10,12};
		
		int k=3;
		int n=Dataa.length-1;
		
		int newarr[]=new int[Dataa.length-1];
		
		
		for(int i=0;i<=Dataa.length-1;i++) {
			newarr[(i+k) % n]=Dataa[i];
		}
		
		System.out.println(Arrays.toString(newarr));
		
		String sent="java is good";
		
		String reverse=Arrays.stream(sent.split(" "))
				.map(e->new StringBuilder(e).reverse())
				.collect(Collectors.joining(" "));
		
		System.out.println(reverse);
		
		System.out.println("Second Highest\n");
		
		int Digits[]= {1,4,5,6,8};
		
		ArrayList<Integer>Sec=Arrays.stream(Digits).boxed()
				.collect(Collectors.toCollection(ArrayList::new));
		
		int sechigh=Sec.stream().sorted((a,b)->b.compareTo(a)).skip(1).findFirst().get();
		
		System.out.println(sechigh);
		
		
		
		
		
		
	}
}
