package hrmanagementsystem;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManagementLogic {

    // Method to write data to a file
    public static void writeToFile(String filePath, String filename, String data) {
        try ( BufferedWriter writer = new BufferedWriter(new FileWriter(filePath + filename, true))) {
            writer.write(data);
            writer.newLine();
        } catch (IOException e) {
        }
    }

    // Method to read data from a file
    public static String readFromFile(String filePath, String filename) {
        StringBuilder data = new StringBuilder();
        try ( BufferedReader reader = new BufferedReader(new FileReader(filePath + filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                data.append(line).append("\n");
            }
        } catch (IOException e) {
        }
        return data.toString();
    }

    // Method to check if an account with the same username and job position already exists
    public static boolean accountExists(String username, String jobPosition) {
    String filePath = "./";
    String filename = "user_data.txt";

    String fileContent = readFromFile(filePath, filename);

    String[] lines = fileContent.split("\n");

    for (String line : lines) {
        if (line.isEmpty()) {
            continue;
        }

        String[] parts = line.split(",");

        String usernameFromFile = parts[0].split("=")[1].trim(); // Extract username
        String jobPositionFromFile = parts[2].split("=")[1].trim(); // Extract job position

        if (usernameFromFile.equals(username) && jobPositionFromFile.equals(jobPosition)) {
            return true; // Account with the same username and job position found
        }
    }

    return false; // Account not found
}



}

