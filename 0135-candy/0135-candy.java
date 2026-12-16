class Solution {
    public int candy(int[] ratings) {

        int n = ratings.length;

        int[] left = new int[n];
        int[] right = new int[n];

        int count = 0;

        for(int i = 0; i < n; i++) {
            left[i] = 1;

            if(i > 0 && ratings[i] > ratings[i-1]) {
                left[i] = left[i-1] + 1;
            }
        }

        for(int i = n-1; i >= 0; i--) {
            right[i] = 1;

            if(i < n-1 && ratings[i] > ratings[i+1]) {
                right[i] = right[i+1] + 1;
            }
        }

        for(int i = 0; i < n; i++) {
            count += Math.max(left[i], right[i]);
        }

        return count;
    }
}