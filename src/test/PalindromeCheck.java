package test;

public class PalindromeCheck {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        String str = "Florence";

        // write java program to check if this string is palindrome?
        String reversed = "";

        for (int i = 0; i < str.length(); i++) {
            reversed = str.charAt(i) + reversed;
        }

        if (str.equalsIgnoreCase(reversed)) {  // Fixed the typo here
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
    }
}
