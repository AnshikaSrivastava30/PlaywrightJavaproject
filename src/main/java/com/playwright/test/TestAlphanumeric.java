package com.playwright.test;

import java.util.UUID;

public class TestAlphanumeric {
    public static void main(String[] args) {
      String reqString = UUID.randomUUID().toString();
        String alphanumericString = reqString.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println("Original String: " + reqString);
        System.out.println("Alphanumeric String: " + alphanumericString);

    }
}
