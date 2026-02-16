package importantprograms;

import java.util.Arrays;
import java.util.Scanner;

public class InsertionSort {

	
	    public static void main(String[] args) {
	    	
	    	int n,count=0;
	    	System.out.println("Enter no of elements:");
	    	Scanner r= new Scanner(System.in);
	    	n=r.nextInt();
	    	int a[]=new int[n];
	    	System.out.println("enter array elements are:");
	    	for(int i=0;i<a.length;i++)
	    	{
	    		a[i]=r.nextInt();
	    	}
	   
	    	
	    	System.out.println("Array elements are:");
	    	for(int i=0;i<a.length;i++)
	    	{
	    		System.out.print(a[i]+" ");
	    	}
	        System.out.println(" ");
	        
	        //insertion sort
	        
	    	System.out.println("Insertion sort:");
	        for (int i = 1; i < a.length; i++) {
	            int key = a[i];
	            int j = i - 1;
	            
	            while (j >= 0 && a[j] > key) {
	                a[j + 1] = a[j];
	                j--;
	            }
	            a[j + 1] = key;
	        }
	        System.out.println(Arrays.toString(a));
	    }
	}


