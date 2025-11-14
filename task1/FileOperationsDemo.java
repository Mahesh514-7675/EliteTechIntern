package task1;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * FileOperationsDemo - Comprehensive demonstration of file operations in Java
 * 
 * This program demonstrates:
 * - Reading text files (multiple methods)
 * - Writing text files
 * - Modifying file contents
 * - Appending to files
 * - Error handling
 * 
 * @author File Operations Demo
 * @version 1.0
 */
public class FileOperationsDemo {
    
    // Constants for file paths
    private static final String SAMPLE_FILE = "sample.txt";
    private static final String OUTPUT_FILE = "output.txt";
    private static final String MODIFIED_FILE = "modified.txt";
    
    public static void main(String[] args) {
        FileOperationsDemo demo = new FileOperationsDemo();
        
        System.out.println("=== Java File Operations Demo ===\n");
        
        // 1. Create and write to a file
        demo.writeToFile();
        
        // 2. Read file using different methods
        demo.readFileLineByLine();
        demo.readEntireFile();
        
        // 3. Append to existing file
        demo.appendToFile();
        
        // 4. Modify file contents
        demo.modifyFileContents();
        
        // 5. Copy file
        demo.copyFile();
        
        // 6. File information
        demo.displayFileInfo();
        
        System.out.println("\n=== Demo Complete ===");
    }
    
    /**
     * Method 1: Write text to a file
     * Uses BufferedWriter for efficient writing
     */
    public void writeToFile() {
        System.out.println("1. WRITING TO FILE");
        System.out.println("-".repeat(50));
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SAMPLE_FILE))) {
            writer.write("Welcome to Java File Operations!\n");
            writer.write("This is line 2.\n");
            writer.write("This is line 3.\n");
            writer.write("Java makes file handling easy.\n");
            writer.write("End of file content.\n");
            
            System.out.println("✓ Successfully wrote to " + SAMPLE_FILE);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Method 2: Read file line by line
     * Uses BufferedReader for memory-efficient reading
     */
    public void readFileLineByLine() {
        System.out.println("2. READING FILE LINE BY LINE");
        System.out.println("-".repeat(50));
        
        try (BufferedReader reader = new BufferedReader(new FileReader(SAMPLE_FILE))) {
            String line;
            int lineNumber = 1;
            
            while ((line = reader.readLine()) != null) {
                System.out.printf("Line %d: %s%n", lineNumber++, line);
            }
            
            System.out.println("✓ Successfully read file line by line");
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Method 3: Read entire file at once
     * Uses Files.readAllLines() for simple reading
     */
    public void readEntireFile() {
        System.out.println("3. READING ENTIRE FILE");
        System.out.println("-".repeat(50));
        
        try {
            List<String> lines = Files.readAllLines(Paths.get(SAMPLE_FILE));
            
            System.out.println("Total lines: " + lines.size());
            System.out.println("Content:");
            lines.forEach(line -> System.out.println("  " + line));
            
            System.out.println("✓ Successfully read entire file");
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Method 4: Append text to existing file
     * Uses FileWriter with append mode enabled
     */
    public void appendToFile() {
        System.out.println("4. APPENDING TO FILE");
        System.out.println("-".repeat(50));
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SAMPLE_FILE, true))) {
            writer.write("--- Appended Content ---\n");
            writer.write("This line was added later.\n");
            writer.write("Timestamp: " + new Date() + "\n");
            
            System.out.println("✓ Successfully appended to " + SAMPLE_FILE);
        } catch (IOException e) {
            System.err.println("Error appending to file: " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Method 5: Modify file contents
     * Reads file, modifies content, and writes back
     */
    public void modifyFileContents() {
        System.out.println("5. MODIFYING FILE CONTENTS");
        System.out.println("-".repeat(50));
        
        try {
            // Read all lines
            List<String> lines = Files.readAllLines(Paths.get(SAMPLE_FILE));
            
            // Modify content
            List<String> modifiedLines = new ArrayList<>();
            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);
                
                // Example modifications:
                // 1. Replace specific text
                line = line.replace("Java", "JAVA");
                
                // 2. Add line numbers
                line = String.format("[%d] %s", i + 1, line);
                
                modifiedLines.add(line);
            }
            
            // Write modified content to new file
            Files.write(Paths.get(MODIFIED_FILE), modifiedLines);
            
            System.out.println("✓ Modified content written to " + MODIFIED_FILE);
            System.out.println("\nModified content preview:");
            modifiedLines.stream().limit(5).forEach(line -> System.out.println("  " + line));
            
        } catch (IOException e) {
            System.err.println("Error modifying file: " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Method 6: Copy file
     * Demonstrates file copying operation
     */
    public void copyFile() {
        System.out.println("6. COPYING FILE");
        System.out.println("-".repeat(50));
        
        try {
            Path source = Paths.get(SAMPLE_FILE);
            Path destination = Paths.get(OUTPUT_FILE);
            
            Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
            
            System.out.println("✓ Successfully copied " + SAMPLE_FILE + " to " + OUTPUT_FILE);
        } catch (IOException e) {
            System.err.println("Error copying file: " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Method 7: Display file information
     * Shows file metadata and properties
     */
    public void displayFileInfo() {
        System.out.println("7. FILE INFORMATION");
        System.out.println("-".repeat(50));
        
        File file = new File(SAMPLE_FILE);
        
        if (file.exists()) {
            System.out.println("File: " + file.getName());
            System.out.println("Path: " + file.getAbsolutePath());
            System.out.println("Size: " + file.length() + " bytes");
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());
            System.out.println("Last modified: " + new Date(file.lastModified()));
        } else {
            System.out.println("File does not exist.");
        }
        System.out.println();
    }
}

/**
 * USAGE INSTRUCTIONS:
 * 
 * 1. Save this file as FileOperationsDemo.java
 * 
 * 2. Compile:
 *    javac FileOperationsDemo.java
 * 
 * 3. Run:
 *    java FileOperationsDemo
 * 
 * 4. Files created:
 *    - sample.txt (original file with content)
 *    - output.txt (copy of sample.txt)
 *    - modified.txt (modified version with line numbers)
 * 
 * KEY CONCEPTS DEMONSTRATED:
 * 
 * - BufferedWriter/BufferedReader: Efficient for large files
 * - FileWriter/FileReader: Simple file I/O
 * - Files class (NIO): Modern Java file operations
 * - Try-with-resources: Automatic resource management
 * - Error handling: Proper exception handling
 * 
 * BEST PRACTICES:
 * 
 * 1. Always use try-with-resources for automatic closing
 * 2. Handle exceptions appropriately
 * 3. Use buffered streams for better performance
 * 4. Consider using NIO (Files class) for modern applications
 * 5. Validate file paths before operations
 */
