class Solution {
    public int maxScoreSightseeingPair(int[] values) {
        int bestLeft = values[0];
        int maxScore = Integer.MIN_VALUE;

        for (int j = 1; j < values.length; j++) {
            maxScore = Math.max(maxScore, bestLeft + values[j] - j);
            bestLeft = Math.max(bestLeft, values[j] + j);
        }

        return maxScore;
    }
}