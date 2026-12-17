class Solution {
    public int maxScore(int[] cardPoints, int k) {

        int n = cardPoints.length;
        int currentSum = 0;

        // Initially take all k cards from the left
        for (int i = 0; i < k; i++) {
            currentSum += cardPoints[i];
        }

        int maxSum = currentSum;
        int right = n - 1;

        // Replace left cards with right cards
        for (int i = k - 1; i >= 0; i--) {

            currentSum -= cardPoints[i];
            currentSum += cardPoints[right];

            right--;

            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}