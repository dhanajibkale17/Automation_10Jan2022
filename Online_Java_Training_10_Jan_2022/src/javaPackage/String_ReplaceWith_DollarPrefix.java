package javaPackage;

public class String_ReplaceWith_DollarPrefix {

	public static void main(String[] args) {
        String input = "input output dhaiut Kapui"; // Original input
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int dollarCount = i + 1; // i starts from 0
            String dollarPrefix = "$".repeat(dollarCount);
            String transformed = dollarPrefix + word.substring(1); // Remove first character
            result.append(transformed);
            
            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        System.out.println(result.toString());
    }
	

}


