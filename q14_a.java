package lab_3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class q14_a {

    public static void main(String[] args) {
        String filePath = "src/lab_3/input.txt"; // You can change this path if needed

        // 1. Create a file
        createFile(filePath);

        // 2. Write to file
        writeFile(filePath);

        // 3. Read from file
        readFile(filePath);
    }

    // Method to create a file
    public static void createFile(String filePath) {
        try {
            File myObj = new File(filePath);
            if (myObj.createNewFile()) {
                System.out.println("File created: " + myObj.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while creating the file.");
            e.printStackTrace();
        }
    }

    // Method to write to a file
    public static void writeFile(String filePath) {
        try {
            FileWriter myWriter = new FileWriter(filePath);
            myWriter.write("My first content in file with java");
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }

    // Method to read from a file
    public static void readFile(String filePath) {
        try {
            File myObj = new File(filePath);
            Scanner myReader = new Scanner(myObj);
            System.out.println("The content of " + myObj.getName() + " is :");
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println(data);
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}
