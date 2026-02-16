package importantprograms;

import java.util.Scanner;

public class MinMax {

	    public static void main(String[] args) {
	    	int max,min;
	    	int a[]= new int[5];
	    	Scanner r= new Scanner(System.in);
	    	System.out.println("enter array elements:");
	    	for(int i=0;i<a.length;i++)
	    	{
	    		a[i]=r.nextInt();
	    		
	    	}
	    	max=a[0];
	    	for(int i=1;i<a.length;i++)
	    	{
	    		if(a[i]>max)
	    		{
	    			max=a[i];
	    		}
	    	}
	    	System.out.println("maximum number:"+ max);
	    	
	    	
	     	min=a[0];
	    	for(int i=1;i<a.length;i++)
	    	{
	    		if(a[i]<min)
	    		{
	    			min=a[i];
	    		}
	    	}
	    	System.out.println("minimum number:"+ min);
	    	
//	        int[] a = {5, 2, 9, 1};
//	        int min = a[0], max = a[0];
//	        for (int x : a) {
//	            if (x < min) min = x;
//	            if (x > max) max = x;
//	        }
//	        System.out.println("Min = " + min);
//	        System.out.println("Max = " + max);
	    }
	}

