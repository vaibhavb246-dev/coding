package importantprograms;
import java.util.Scanner;
import java.util.Arrays;
public class SelectionSort {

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
	        
	        
	        
	        //selection sort
	        for(int i=0;i<a.length-1;i++)
	        {
	        	int smallest=i;
	        	for(int j=i+1;j<a.length;j++)
	        	{
	        		if(a[smallest]>a[j])
	        		{
	        			smallest=j;

	        		}
	        	}
	        	int temp=a[smallest];
	        	a[smallest]=a[i];
	        	a[i]=temp;
	        	
	        }
	      System.out.println(Arrays.toString(a));
	       
		}

		

	}



