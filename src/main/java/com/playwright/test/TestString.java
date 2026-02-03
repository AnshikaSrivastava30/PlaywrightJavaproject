package com.playwright.test;

public class TestString {
    public static void main(String[] args) {
        String Input = "HelLo, Playwright!";
        int length = Input.length();
        System.out.println("Length of the string: " + length);
        char c= Input.charAt(length - 1);
        System.out.println("Character at index 1: " + c);
        String Input2= "Hello, Playwrigaht!";
        // Equals method example in Java - Compares two strings for content equality.
        System.out.println(Input.equalsIgnoreCase(Input2));

        // CompareTo method example in Java - Compares two strings lexicographically.
        String a= "car";
        String b= "carpet";
        System.out.println(a.compareTo(b));

        System.out.println("Substring ---" +(Input.substring(0,5)));
        System.out.println("Replace ---" +(Input.replace("HelLo","Hi")));
        int i = Input.indexOf("a");
        System.out.println("Index of 'a' ---" + i);
        int j = 10;
        String str = String.valueOf(j);
        System.out.println("String value of integer 10 is ---" + str);


    }
}
