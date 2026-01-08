package com.assignment.enterprise_library;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        System.out.println("--- BCrypt Password Encoder Utility ---");
        System.out.println("Instructions: Enter a password to hash, or type 'exit' to quit.");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("\n> ");
                String input = scanner.nextLine().trim();

                if ("exit".equalsIgnoreCase(input.trim())) {
                    System.out.println("Closing utility...");
                    break;
                }

                if (input.isEmpty()) {
                    continue;
                }

                String encodedPassword = encoder.encode(input);
                System.out.println("BCrypt Hash: " + encodedPassword);
            }
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        }
    }
}

