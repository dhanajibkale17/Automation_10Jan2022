package SeleniumAssignment;


import java.util.HashSet;

public class StringRemoveDuplicateAndSumOfDigit {
    public static void main(String[] args) {
        String str = "abc11sde12djj33";

        // For removing duplicates
        StringBuilder uniqueChars = new StringBuilder();
        HashSet<Character> seen = new HashSet<>();

        // For summing digits
        int digitSum = 0;

        for (char ch : str.toCharArray()) {
            // If it's a digit, add to sum
            if (Character.isDigit(ch)) {
                digitSum += Character.getNumericValue(ch);
            }

            // If character is not seen before, append and mark as seen
            if (!seen.contains(ch)) {
                seen.add(ch);
                uniqueChars.append(ch);
            }
        }

        System.out.println("Original String: " + str);
        System.out.println("String after removing duplicates: " + uniqueChars);
        System.out.println("Sum of digits: " + digitSum);
    }
}
