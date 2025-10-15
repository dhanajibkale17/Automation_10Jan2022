package javaPackage;

import java.util.Scanner;
import java.util.regex.Pattern;


public class String_ReplaceCharWithDollarSequence {
	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input string and character to replace
        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();

        System.out.print("Enter the character to replace: ");
        char targetChar = scanner.next().charAt(0);

        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String dollarSequence = "$".repeat(i + 1);
            String transformedWord = word.replace(Character.toString(targetChar), dollarSequence);
            result.append(transformedWord);

            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        System.out.println("Output: " + result);
        scanner.close();
    }

}
