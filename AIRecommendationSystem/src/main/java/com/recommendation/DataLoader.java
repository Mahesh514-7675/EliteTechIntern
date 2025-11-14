package com.recommendation;

import java.io.File;
import java.nio.file.Paths;

import org.apache.mahout.cf.taste.impl.model.file.FileDataModel;
import org.apache.mahout.cf.taste.model.DataModel;

public class DataLoader 
{
	 public static DataModel loadDataModel() {
	        try {
	            // Build the absolute path of data.csv
	            String filePath = Paths.get(System.getProperty("user.dir"), "data", "data.csv").toString();
	            File dataFile = new File(filePath);

	            // Print confirmation for debugging
	            System.out.println("📁 Loading dataset from: " + dataFile.getAbsolutePath());

	            // Create Mahout DataModel
	            return new FileDataModel(dataFile);

	        } catch (Exception e) {
	            System.err.println("❌ Failed to load DataModel: " + e.getMessage());
	            return null;
	        }
	    }

}