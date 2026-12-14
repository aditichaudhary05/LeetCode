class Solution {
    public int[] singleNumber(int[] nums) {
        int xorr=0;
        int rightmost=0;
        int b1=0;
        int b2=0;
        for(int i=0; i<nums.length; i++){
            xorr=xorr^nums[i];
            rightmost = xorr & -xorr;
        }
        for(int i=0; i<nums.length; i++){
            if((nums[i] & rightmost)!=0){
                b1=b1^nums[i];
            }else{
                b2=b2^nums[i];
            }
        }
        return new int[]{b1, b2};
    }
}