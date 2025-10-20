package com.cs;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Playfair Cipher ===");
        System.out.print("Enter key: ");
        String key = sc.nextLine();

        PlayfairCipher cipher;
        try {
            cipher = new PlayfairCipher(key);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Encrypt text");
            System.out.println("2. Decrypt text");
            System.out.println("3. Exit");
            System.out.print("> ");

            String choice = sc.nextLine().trim();

            if (choice.equals("3")) {
                System.out.println("Goodbye!");
                break;
            }

            System.out.print("Enter text: ");
            String text = sc.nextLine();
            try {
                switch (choice) {
                    case "1" -> {
                        String encrypted = cipher.encrypt(text);
                        System.out.println("Encrypted: " + encrypted);
                    }
                    case "2" -> {
                        String decrypted = cipher.decrypt(text);
                        System.out.println("Decrypted: " + decrypted);
                    }
                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}
