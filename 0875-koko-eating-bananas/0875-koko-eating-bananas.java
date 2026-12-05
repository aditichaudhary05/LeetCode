class Solution {

    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;

        for(int pile : piles) {
            high = Math.max(high, pile);
        }

        while(low <= high) {

            int mid = low + (high - low) / 2;

            long totalH = 0;

            for(int pile : piles) {

                totalH += (pile + (long)mid - 1) / mid;

                if(totalH > h) break;
            }

            if(totalH <= h) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return low;
    }
}