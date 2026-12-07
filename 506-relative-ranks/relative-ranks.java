import java.util.*;

class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        String[] result = new String[n];

        int[] sorted = score.clone();
        Arrays.sort(sorted);

        Map<Integer, String> rankMap = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int rank = i + 1;
            int points = sorted[n - 1 - i];

            if (rank == 1) {
                rankMap.put(points, "Gold Medal");
            } else if (rank == 2) {
                rankMap.put(points, "Silver Medal");
            } else if (rank == 3) {
                rankMap.put(points, "Bronze Medal");
            } else {
                rankMap.put(points, String.valueOf(rank));
            }
        }

        for (int i = 0; i < n; i++) {
            result[i] = rankMap.get(score[i]);
        }

        return result;
    }
}