package com.playwright.test;

import java.util.HashMap;
import java.util.Map;

public class StringCodePractice {
    public static void main(String[] args) {
        //Reverse a String
        StringCodePractice scp = new StringCodePractice();
        String reverse = scp.reverseString();
        System.out.println("Reversed String: " + reverse);
        //Check if a String is Palindrome
        boolean isPalindrome = scp.palindromeString();
        System.out.println("Is Palindrome: " + isPalindrome);
        //Count Character Occurrence in a String
        scp.CharacterOcurance();


    }

    public String reverseString() {
        String input = "Änshika";
        String reversed = "";
        for (int i = (input.length() - 1); i >= 0; i--) {
            reversed += input.charAt(i);
        }
        return reversed;
    }

    public boolean palindromeString() {
        String input = "Änshika";
        String reversed = "";
        for (int i = (input.length() - 1); i >= 0; i--) {
            reversed += input.charAt(i);
        }
        return (input.equals(reversed));
    }

    public void CharacterOcurance() {
        String input = "Anshika";
        int count = 0;
        Map<Character, Integer> charCountMap = new HashMap<>();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (charCountMap.containsKey(ch)) {
                charCountMap.put(ch, charCountMap.get(ch) + 1);
            } else {
                charCountMap.put(ch, 1);
            }
        }
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            System.out.println("Character: " + entry.getKey() + ", Occurrence: " + entry.getValue());

        }
    }
}


