package importantprograms;

public class MissingNumber {
	
	    public static void main(String[] args) {
	        int[] a = {1,2,4,5};
	        int n = 5;	        
	        int sum = n * (n + 1) / 2;	       
	        int arrSum = 0;
//	        for (int num : a) arrSum =arrSum + num;
	        for(int i=0;i<a.length;i++)
	        {
	        	arrSum =arrSum + a[i];
	        }
	        System.out.println("Missing = " + (sum - arrSum));
	    }
	}

