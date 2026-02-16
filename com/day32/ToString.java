package com.day32;

public class ToString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="VIRAT";
		String s2="VIRU";
		
		int res=s1.compareTo(s2);
		System.out.println(res);
		
		if(res>0)
		{
			System.out.println("s1 is greter");
		} 
		else if(res<0) {
			System.out.println("s2 is grater");
		}
		else {
			System.out.println("boyh are same ");
		}
	}

}
