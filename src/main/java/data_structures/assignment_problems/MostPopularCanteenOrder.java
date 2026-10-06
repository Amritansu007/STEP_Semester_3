package data_structures.assignment_problems;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MostPopularCanteenOrder {

    public static String mostPopular(List<String> orders) {
        Map<String, Integer> count = new HashMap<>();

        for (String item : orders) {
            count.put(item, count.getOrDefault(item, 0) + 1);
        }

        String popular = orders.get(0);
        int max = count.get(popular);

        for (String item : orders) {
            if (count.get(item) > max) {
                popular = item;
                max = count.get(item);
            }
        }

        return "(" + popular + ", " + max + ")";
    }

    public static void main(String[] args) {
        List<String> orders = List.of(
                "dosa", "idli", "vada", "dosa",
                "idli", "dosa", "tea"
        );

        System.out.println(mostPopular(orders));
    }
}