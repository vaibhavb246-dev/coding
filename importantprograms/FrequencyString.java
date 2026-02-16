package importantprograms;

public class FrequencyString {
	
	    public static void main(String[] args) {
	        String s = "hello";
	        for (int i = 0; i < s.length(); i++) {
	            char c = s.charAt(i);
	            int count = 0;
	            for (int j = 0; j < s.length(); j++)
	                if (s.charAt(j) == c) count++;
	            System.out.println(c + " = " + count);
	        }
	    }
	}

