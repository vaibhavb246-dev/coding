package importantprograms;

import java.util.Scanner;

public class PalindromeString {

	
	    public static void main(String[] args) {
	    	Scanner r= new Scanner(System.in);
	    	System.out.println("enter a string:");
	    	String s=r.nextLine();
	        
	        String rev = "";
	        for (int i = s.length() - 1; i >= 0; i--) 
	        {
	            rev += s.charAt(i);
	        }
	        System.out.println(s.equals(rev) ? "Palindrome" : "Not Palindrome");
	    }
	}


