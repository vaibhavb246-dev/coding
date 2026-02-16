  // input a[5]=10,20,30,40,50------>50,40,30,20,10
package importantprograms;

import java.util.Scanner;

public class ReverseInteger {
	
	    public static void main(String[] args) {
	    	
	    	int a[]= new int[5];
	    	Scanner r= new Scanner(System.in);
	    	System.out.println("enter elements in array");
	    	for(int i=0;i<a.length;i++)
	    	{
	    		a[i]=r.nextInt();
	    		
	    	}
	    	System.out.println("array elements are:");
	    	for(int i=0;i<a.length;i++)
	    	{
	    		System.out.print(a[i]+" ");
	    	}
	    	
	    	System.out.println(" reverse array elements are:");
	    	for(int i=a.length-1;i>=0;i--)
	    	{
	    		System.out.print(a[i]+" ");
	    	}
	    	
//	        int n = 1234, rev = 0;
//	        while (n > 0) {
//	            rev = rev * 10 + n % 10;
//	            n /= 10;
//	        }
//	        System.out.println(rev);
	    }
	}

