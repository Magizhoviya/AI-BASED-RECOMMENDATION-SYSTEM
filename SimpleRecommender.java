import java.util.*;

public class SimpleRecommender {

    public static void main(String[] args) {
        // Sample product ratings by users
        Map<String, Map<String, Integer>> userRatings = new HashMap<>();

        // User1's ratings
        Map<String, Integer> user1 = new HashMap<>();
        user1.put("Laptop", 5);
        user1.put("Phone", 4);
        userRatings.put("User1", user1);

        // User2's ratings
        Map<String, Integer> user2 = new HashMap<>();
        user2.put("Laptop", 4);
        user2.put("Tablet", 5);
        userRatings.put("User2", user2);

        // User3's ratings
        Map<String, Integer> user3 = new HashMap<>();
        user3.put("Phone", 5);
        user3.put("Tablet", 4);
        userRatings.put("User3", user3);

        // User4's ratings (new user)
        Map<String, Integer> user4 = new HashMap<>();
        user4.put("Headphones", 5);
        user4.put("Smartwatch", 4);
        userRatings.put("User4", user4);

        // Recommend products for User1
        recommendProducts("User1", userRatings);
    }

    public static void recommendProducts(String targetUser, Map<String, Map<String, Integer>> allRatings) {
        Map<String, Integer> targetRatings = allRatings.get(targetUser);
        Set<String> recommendedProducts = new HashSet<>();

        for (Map.Entry<String, Map<String, Integer>> entry : allRatings.entrySet()) {
            String otherUser = entry.getKey();
            if (otherUser.equals(targetUser)) continue;

            Map<String, Integer> otherRatings = entry.getValue();
            for (Map.Entry<String, Integer> productRating : otherRatings.entrySet()) {
                String product = productRating.getKey();
                int rating = productRating.getValue();

                // Recommend if target user hasn't rated it and rating is 4 or more
                if (!targetRatings.containsKey(product) && rating >= 4) {
                    recommendedProducts.add(product);
                }
            }
        }

        // Print recommendations
        System.out.println("Recommended products for " + targetUser + ":");
        if (recommendedProducts.isEmpty()) {
            System.out.println("No recommendations found.");
        } else {
            for (String product : recommendedProducts) {
                System.out.println("- " + product);
            }
        }
    }
}
