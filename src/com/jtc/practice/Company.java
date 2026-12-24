package com.jtc.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Delloite{
	
	int did;
	String ename;
	int esal;
	String edept;
	int exp;
	
	
	public Delloite(int did, String ename, int esal, String edept, int exp) {
		super();
		this.did = did;
		this.ename = ename;
		this.esal = esal;
		this.edept = edept;
		this.exp = exp;
	}


	public int getDid() {
		return did;
	}


	public void setDid(int did) {
		this.did = did;
	}


	public String getEname() {
		return ename;
	}


	public void setEname(String ename) {
		this.ename = ename;
	}


	public int getEsal() {
		return esal;
	}


	public void setEsal(int esal) {
		this.esal = esal;
	}


	public String getEdept() {
		return edept;
	}


	public void setEdept(String edept) {
		this.edept = edept;
	}


	public int getExp() {
		return exp;
	}


	public void setExp(int exp) {
		this.exp = exp;
	}


	@Override
	public String toString() {
		return "Delloite [did=" + did + ", ename=" + ename + ", esal=" + esal + ", edept=" + edept + ", exp=" + exp
				+ "]";
	}	
}

public class Company {

	public static void main(String[] args) {
		
		ArrayList<Delloite>Data=new ArrayList<>();
		
		Data.add(new Delloite(1,"Akshay",85000,"IT",4));
		Data.add(new Delloite(2,"Kevin",185000,"IT",5));
		Data.add(new Delloite(3,"Yuri",95000,"HR",6));
		Data.add(new Delloite(4,"Jerry",75000,"HR",5));
		Data.add(new Delloite(5,"Eric",79000,"Ops",4));
		Data.add(new Delloite(6,"Ronny",89000,"Ops",5));
		Data.add(new Delloite(7,"Nova",85000,"Sales",4));
		
		
		System.out.println("Average salary\n");
		
	Map<String, Double>Avg=Data.stream()
			.collect(Collectors.groupingBy(Delloite::getEdept,Collectors.averagingInt(Delloite::getEsal)));
	
	System.out.println(Avg);
	
	System.out.println("Total salary departmentwise\n");
		
     Map<String, Integer>Total=Data.stream()
    		 .collect(Collectors.groupingBy(Delloite::getEdept,Collectors.summingInt(Delloite::getEsal)));
     
     System.out.println(Total);
		
		
		
		System.out.println("Grouping employees Department wise\n");
		
		Map<String, List<Delloite>>Group=Data.stream()
				.collect(Collectors.groupingBy(Delloite::getEdept));
		
		Group.forEach((name,dept)->{
			System.out.println(name+"-"+dept);
		});
		
		System.out.println("Max deptwise\n");
		
	Map<String, Optional<Delloite>>Deptwise=Data.stream()
			.collect(Collectors.groupingBy(Delloite::getEdept,Collectors.maxBy(Comparator.comparingInt(Delloite::getEsal))));
	
	System.out.println(Deptwise);
	
	System.out.println("Second Highest Departmentwise\n");
		
	
	Map<String, Object>Sechighest=Data.stream()
			.collect(Collectors.groupingBy(Delloite::getEdept,
					Collectors.collectingAndThen(Collectors.toList(), 
							e->e.stream().sorted((a,b)->b.getEsal()-a.getEsal()).skip(1).findFirst())));
	
	
	System.out.println(Sechighest);
	
	
	System.out.println("Duplicate element\n");
	
	List<String>Cars=Arrays.asList("Thar","Thar","Fortuner","Endeavour","xxx");
	
	List<String>Dup=Cars.stream().filter(e->Collections.frequency(Cars,e)>1)
			.toList();
	
	System.out.println(Dup);
	
	System.out.println("Count\n");
	
	
		String name="ABC123!@#";
		
		int alpha=0; int digit=0; int spec=0;
		
		
		for(int i=0;i<=name.length()-1;i++) {
			
			char ch=name.charAt(i);
			
			if(Character.isAlphabetic(ch)) {
				alpha++;
			}else if(Character.isDigit(ch)) {
				digit++;
			}else {
				spec++;
			}
		}
		
		System.out.println(alpha);
		System.out.println(digit);
		System.out.println(spec);
		
		
		String org="HCL";
		
		char tar='L';    char rem='G';
		StringBuilder SB=new StringBuilder();
		
		for(int i=0;i<=org.length()-1;i++) {
			char ch=org.charAt(i);
			
			if(ch==tar) {
				SB.append(rem);
			}else {
				SB.append(ch);
			}
		}
		
		System.out.println(SB);
		
		System.out.println("\n");
		
		String comps[]= {"HCL","TCS","Capg","Delloite","Genpact"};
		
		  
		
		
		for(int i=0;i<=comps.length-1;i++) {
			if(comps[i].equals("Genpact")) {
				comps[i]="Birlasoft";
			}
		}
		
		System.out.println(Arrays.toString(comps));
		
		
	}
}
