package basics.java;

public class StringHandling {
	
	    public static void main(String[] args) {
	        
	        // Creating Strings
	        String s1 = "Hello";                
	        String s2 = new String("World");     

	        // Concatenation
	        String result = s1 + " " + s2;
	        System.out.println("Concatenation: " + result);

	        // Length of string
	        System.out.println("Length of s1: " + s1.length()); 

	        // Char at position
	        System.out.println("Character at index 1 in s1: " + s1.charAt(1)); 

	        // Substring
	        System.out.println("Substring of result (0 to 5): " + result.substring(0, 5)); 

	       
	        // Upper and Lower case
	        System.out.println("Uppercase: " + result.toUpperCase()); 
	        System.out.println("Lowercase: " + result.toLowerCase());

	        // Replace
	        System.out.println("Replace World with Java: " + result.replace("World", "Java"));

	        // Trim (removes extra spaces)
	        String s4 = "   Java Programming   ";
	        System.out.println("Before Trim: '" + s4 + "'");
	        System.out.println("After Trim: '" + s4.trim() + "'");

	       
	        

	    }
	}



