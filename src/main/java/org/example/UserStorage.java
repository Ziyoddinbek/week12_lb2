package org.example;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class UserStorage {

    private static final String FILE_PATH = "users.txt";
    private static final String SEPARATOR = "|";

    // Returns null if saved successfully, or an error message string
    public static String saveUser(String username, String password, String email) {
        // Check for duplicates
        List<String[]> users = loadAllUsers();
        for (String[] user : users) {
            if (user[0].equalsIgnoreCase(username)) {
                return "Username already exists.";
            }
            if (user[2].equalsIgnoreCase(email)) {
                return "Email already registered.";
            }
        }

        // Append new user to file
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_PATH, true))) {
            writer.write(username + SEPARATOR + password + SEPARATOR + email);
            writer.newLine();
        } catch (IOException e) {
            return "Error saving user: " + e.getMessage();
        }

        return null; // success
    }

    // Returns the username if login is valid, null otherwise
    public static String validateLogin(String username, String password) {
        List<String[]> users = loadAllUsers();
        for (String[] user : users) {
            if (user[0].equalsIgnoreCase(username) && user[1].equals(password)) {
                return user[0]; // return stored username (preserves original casing)
            }
        }
        return null;
    }

    // Load all users from file as [username, password, email] arrays
    private static List<String[]> loadAllUsers() {
        List<String[]> users = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return users;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\|", 3);
                if (parts.length == 3) {
                    users.add(parts);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading users file: " + e.getMessage());
        }

        return users;
    }
}