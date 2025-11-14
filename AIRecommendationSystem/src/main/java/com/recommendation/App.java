package com.recommendation;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;

/**
 * Hello world!
 *
 */
public class App
{
	 public static void main(String[] args) {

	        try {
	            System.out.println("====================================");
	            System.out.println("🤖  AI-BASED PRODUCT RECOMMENDER");
	            System.out.println("====================================");

	            // ✅ Load data model (ratings)
	            DataModel model = DataLoader.loadDataModel();

	            // ✅ Load user and item info (CSV files)
	            Map<Long, String> users = CSVReaderUtil.readIdNameCSV("users.csv");
	            Map<Long, String> items = CSVReaderUtil.readIdNameCSV("items.csv");

	            // ✅ Initialize recommender engine
	            RecommendationEngine engine = new RecommendationEngine(model);

	            // ✅ Input user ID
	            Scanner sc = new Scanner(System.in);
	            System.out.print("Enter User ID (1–7): ");
	            long userId = sc.nextLong();
	            String userName = users.getOrDefault(userId, "Unknown User");

	            // ✅ Get recommendations (3 items)
	            List<RecommendedItem> recommendations = engine.getRecommendations(userId, 3);

	            // ✅ Display results
	            System.out.println("\n==========================================");
	            System.out.println("💡 Recommendations for " + userName + " (User ID: " + userId + ")");
	            System.out.println("==========================================");

	            if (recommendations.isEmpty()) {
	                System.out.println("⚠ No new recommendations found.");
	            } else {
	                for (RecommendedItem rec : recommendations) {
	                    String itemName = items.getOrDefault(rec.getItemID(), "Unknown Item");
	                    System.out.printf("👉 %-30s ⭐ %.2f%n", itemName, rec.getValue());
	                }
	            }

	            System.out.println("==========================================");

	            sc.close();

	        } catch (Exception e) {
	            System.err.println("❌ Error: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }
}