package importantprograms;

import java.util.Scanner;

public class Bubblesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         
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
        
        //bubble sort
        for(int i=0;i<a.length-1;i++)
        {
        	for(int j=0;j<a.length-i-1;j++)
        	{
        		if(a[j]>a[j+1])
        		{
        			int temp=a[j];
        			a[j]=a[j+1];
        			a[j+1]=temp;
        			
        		}
        	}
        	
        }
       printArray(a);
       
	}

	private static void printArray(int[] a) {
		// TODO Auto-generated method stub
		System.out.println("arraty print ");
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
	}

}
