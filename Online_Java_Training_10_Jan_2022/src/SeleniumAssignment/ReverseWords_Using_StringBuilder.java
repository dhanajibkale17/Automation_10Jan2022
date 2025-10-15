package SeleniumAssignment;



public class ReverseWords_Using_StringBuilder{
	
	//Using_StringBuilder
	public static String Using_StringBuilder()
	{
		String str = "Dhanaji Kale";
        String[] words = str.split(" ");
        StringBuilder reversedString = new StringBuilder();

        for (String word : words) {
            StringBuilder reverseWord = new StringBuilder(word);
            reversedString.append(reverseWord.reverse()).append(" ");
        }

        // Trim the final string to remove extra space at the end
        System.out.println("Original: " + str);
        System.out.println("Reversed Words: " + reversedString.toString().trim());
		
        return str;
	}
	
	
	//Not Using_StringBuilder 
	// Function to reverse each word manually
    public static String Not_Using_StringBuilder() 
    {
    	
    	String input = "Dhanaji Kale";
        String[] words = input.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String reversedWord = "";
            for (int j = words[i].length() - 1; j >= 0; j--) {
                reversedWord += words[i].charAt(j);
            }
            result += reversedWord + " ";
        }

        System.out.println("Original: " + input);
        System.out.println("Reversed Words: " + result.trim());
		return input;
    	
     }
        
    
	
    public static void main(String[] args) {
    	
    	//Using_StringBuilder();
    	
    	Not_Using_StringBuilder();   	   	
        
    }
}
