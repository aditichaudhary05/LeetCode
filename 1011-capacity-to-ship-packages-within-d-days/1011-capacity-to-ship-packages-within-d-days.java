class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int max = 0;
        int sum = 0;

        for(int i = 0; i < weights.length; i++) {
            sum += weights[i];
            max = Math.max(max, weights[i]);
        }
        
        int low = max;
        int high = sum;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            int requiredDays = 1;
            int currentWeight = 0;

            for(int i = 0; i < weights.length; i++) {

                if(currentWeight + weights[i] <= mid) {
                    currentWeight += weights[i];
                }
                else {
                    requiredDays++;
                    currentWeight = weights[i];
                }
                if(requiredDays > days) break;
            }

            if(requiredDays <= days) {
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return low;
    }
}