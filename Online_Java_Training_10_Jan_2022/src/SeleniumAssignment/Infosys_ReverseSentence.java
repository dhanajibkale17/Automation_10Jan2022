package SeleniumAssignment;

public class Infosys_ReverseSentence {
	
//	 public static void main(String[] args) {
//	        String input = "today its raining"; //Output = raining its today 
//	        String[] words = input.split(" ");
//	        String output = "";
//
//	        for (int i = words.length - 1; i >= 0; i--) {
//	            output += words[i];
//	            if (i != 0) {
//	                output += " ";
//	            }
//	        }
//	        System.out.println("Output = " + output + " ");
//	    }
	
	
//	 public static void main(String[] args) {
//	        String sentence = "today its raining"; //Reversed order: raining its today
//	        String[] words = sentence.split(" ");
//	        String result = "";
//
//	        for (int i = words.length - 1; i >= 0; i--) {
//	            result += words[i];
//	            if (i != 0) {
//	                result += " ";
//	            }
//	        }
//	        System.out.println("Reversed order: " + result);
//	    }
	 
	 public static void main(String[] args) {
	        String input[] = "today its raining".split(" "); //Reversed order: raining its today
	       // String[] words = sentence.split(" ");
	        String output = "";

	        for (int i = input.length-1; i >= 0; i--) {
	        	output += input[i] +" ";
	            if (i != 0) {
	                output += " ";
	            }
	        }
	        System.out.println("Reversed order: " + output);
	    }

}
