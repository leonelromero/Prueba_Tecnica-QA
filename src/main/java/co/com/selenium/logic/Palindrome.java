package co.com.selenium.logic;

public class Palindrome {
    public static boolean isPalindrome(String word) {
        String clean = word.replaceAll("\s+", "").toLowerCase();
        return new StringBuilder(clean).reverse().toString().equals(clean);
    }
}
