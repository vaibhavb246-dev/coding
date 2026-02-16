package importantprograms;

import java.util.Scanner;

public class Prime {
	
	    public static void main(String[] args) {
	    	int count =0;
	    	System.out.println("enter integer number:");
	    	Scanner r= new Scanner (System.in);
	    	int n=r.nextInt();
	  for(int i=1;i<=n;i++)
	  {
		  if(n%i==0)
		  {
			  count++;
		  }
	  }
	  if(count==2)
	  {
		  System.out.println("prime number.");
	  }
	  else
	  {
		  System.out.println("not prime number.");
	  }
//	        int num = 7;
//	        boolean prime = true;
//	        for (int i = 2; i <= num/2; i++)
//	            if (num % i == 0) prime = false;
//	        System.out.println(prime ? "Prime" : "Not Prime");
	    }
	}

