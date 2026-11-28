package Udemy.Module5_SearchAndSort;

import java.util.*;

public class Problem8_MinimumBadness {

    public static int minimumBadness (Map<String, Integer> preferredPositions) {

        String[] result = new String[preferredPositions.size()+1];

        List<String>[] buckets = new ArrayList[preferredPositions.size()+1];
        for (int i=0; i<buckets.length; i++) {
            List<String> bucketList = new ArrayList<>();
            buckets[i] = bucketList;
        }

        for (String team:preferredPositions.keySet()) {
            int preferredPosition = preferredPositions.get(team);
            buckets[preferredPosition].add(team);
        }

        int idx = 1;
        for (int i=1; i<buckets.length; i++) {
            if (!buckets[i].isEmpty()) {
                for (int j=0; j<buckets[i].size(); j++) {
                    result[idx] = buckets[i].get(j);
                    idx++;
                }
            }
        }

        int answer = 0;
        for (int i=1; i<result.length; i++) {
            answer += Math.abs(i-preferredPositions.get(result[i]));
        }

        return answer;
    }

    public static void main (String[] args) {

        Map<String, Integer> preferredPositions = new HashMap<>();
        preferredPositions.put("TeamA", 1);
        preferredPositions.put("TeamB", 2);
        preferredPositions.put("TeamC", 2);
        preferredPositions.put("TeamD", 1);
        preferredPositions.put("TeamE", 5);
        preferredPositions.put("TeamF", 7);
        preferredPositions.put("TeamG", 7);

        // 5
        System.out.println(minimumBadness(preferredPositions));
    }
}
