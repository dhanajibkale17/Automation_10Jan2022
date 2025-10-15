package javaPackage;


import java.util.Scanner;

class String_countCharOccurrences {

    // Method to count occurrences of a character in a string
    public static int countCharOccurrences(String input, char targetChar) {
        int count = 0;
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == targetChar) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: String
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Input: Character
        System.out.print("Enter a character to count: ");
        char targetChar = scanner.next().charAt(0);  // read first char only

        // Call method
        int count = countCharOccurrences(input, targetChar);

        // Output
        if (count > 0) {
            System.out.println("The character '" + targetChar + "' occurs " + count + " times.");
        } else {
            System.out.println("Character '" + targetChar + "' not found in the string.");
        }

        scanner.close();
    }
}
