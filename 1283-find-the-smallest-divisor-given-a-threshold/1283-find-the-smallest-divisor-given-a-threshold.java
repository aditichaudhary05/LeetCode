class Solution {
    public int smallestDivisor(int[] nums, int threshold) {

        int low = 1;
        int high = 0;

        // Find maximum element
        for(int num : nums){
            high = Math.max(high, num);
        }

        while(low <= high){

            int mid = low + (high - low) / 2;

            double sum = 0;

            // Calculate sum using current divisor
            for(int i = 0; i < nums.length; i++){
                sum += Math.ceil((double) nums[i] / mid);
            }

            if(sum <= threshold){
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }

        return low;
    }
}