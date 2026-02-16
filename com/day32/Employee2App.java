package com.day32;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Collections;


public class Employee2App {
	public static void main(String[] args) {
		Employe e =new Employe(101,"Rupesh",200);
		Employe e1=new Employe(104,"Rakesh",210);
		Employe e2=new Employe(105,"Ramesh",250);
		Employe e3=new Employe(102,"Bhupesh",230);
		Employe e4=new Employe(103,"Mukesh",20);
		
		ArrayList al= new ArrayList();
		al.add(e1);
		al.add(e);
		al.add(e2);
		al.add(e3);
		al.add(e4);
	
		
		
		Collections.sort(al);
		System.out.println(al);
		
		
		
		
		
	}

}
class Employe implements Comparable{
	int id;
	String name;
	int salary;
	
	public Employe(String name, int age, String gender) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
	}
	public int getId() {
		return id;
	}
		
	public String getName() {
		return name;
	}
	
	public int getSalary() {
		return salary;
	}
	public String toString() {       //toString is a object mthode  which is we want to override
		return name+"  "+id+" "+salary;
	}
//	public int compareTo(Object o) {      //toString is a object mthode  which is we want to override
//		if(this.id>(((Employe)(o)).id)) {
//			return 1;
//		}
	
	public int compareTo(Object o) {      //toString is a object mthode  which is we want to override
		int res=(this.name).compareTo((((Employee)(o)).name)); 
			if(res>0) {
				return 1;
			}
			
		
		else {
			return -1;
		}
		
		
		
		
	}
}


