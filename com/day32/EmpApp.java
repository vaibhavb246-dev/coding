

package com.day32;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class EmpApp {

	public static void main(String[] args) {
		 
         Emp e  = new Emp(101,"Rupesh",200);
         Emp e3 = new Emp(104,"Rakesh",210);
         Emp e4 = new Emp(105,"Ramesh",250);
         Emp e1 = new Emp(102,"Bhupesh",230);
         Emp e2 = new Emp(103,"Mukesh",20);
//         
         ArrayList al =new ArrayList();
         al.add(e);
         al.add(e1);
         al.add(e2);
         al.add(e3);
         al.add(e4);
         Collections.sort(al);
         System.out.println(al);
       
//         System.out.println(e);     //e.toString()
	}
}
class Emp implements Comparable {
	int id;
	String name;
	int salary;
	public Emp(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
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
	public String toString(){
		return id+" "+name+" "+salary;
	}
	
//	@Override
//	public int compareTo(Object o) {
		
//		if(this.id>o.id) {
		
//		if(this.id>((Emp)(o)).id) {
//			return 1;
//			
//		}
//		else {
//			return -1;
//			
//		}
		
		
//		@Override
//		public int compareTo(Object o) {
			
//		if(this.salary>((Emp)(o)).salary) {
//			return 1;
//			
//		}
//		else {
//			return -1;
//			
//		}
		
		
		
		@Override
		public int compareTo(Object o) {
			
		int res=(this.name).compareTo((((Emp)(o)).name));
		if(res>0) {
			return 1;

		
		}
		else
		return -1;
	 }
		
		
		 }
	
	
	







		//Program-1
//		if(this.id>(((Employee)(o)).id)) {
//			return 1;
//		}
		
		//Program-2
//		if(this.salary>(((Employee)(o)).salary)) {
//			return 1;
//		}
		
		
		//using equals()
		
//		if(this.name.equals(((Employee)(o)).name)) {
//			return 1;
//		}
		
		//using compareTo()
		//Program-3
//		int res=(this.name).compareTo((((Employee)(o)).name));
//		if(res>0) {
//			return 1;
//		}
//		else
//		return -1;
	// }
	
	

