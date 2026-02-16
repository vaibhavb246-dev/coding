package importantprograms;

public class RemoveDuplicates {
	
	    public static void main(String[] args) {
	        String s = "programming";
	        String result = "";
	        for (char c : s.toCharArray())
	            if (!result.contains("" + c))
	                result += c;
	        System.out.println(result);
	    }
	}

