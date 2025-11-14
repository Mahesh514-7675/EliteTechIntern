package com.recommendation;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class CSVReaderUtil 
{
	public static Map<Long, String> readIdNameCSV(String filename) {
        Map<Long, String> map = new HashMap<>();
        String path = Paths.get(System.getProperty("user.dir"), "data", filename).toString();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length == 2) {
                    long id = Long.parseLong(parts[0].trim());
                    String name = parts[1].trim();
                    map.put(id, name);
                }
            }
        } catch (IOException e) {
            System.err.println("❌ Error reading file " + filename + ": " + e.getMessage());
        }
        return map;
	}

}