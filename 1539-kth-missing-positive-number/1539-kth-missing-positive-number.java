class Solution {
    public int findKthPositive(int[] arr, int k) {

        ArrayList<Integer> missing = new ArrayList<>();

        int num = 1;
        int j = 0;

        while(missing.size() < k) {

            if(j < arr.length && arr[j] == num) {
                j++;
            }
            else {
                missing.add(num);
            }

            num++;
        }

        return missing.get(k - 1);
    }
}