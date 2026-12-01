class Solution {
    public int longestConsecutive(int[] nums) {

        if (nums.length == 0) return 0;

        int longest = 1;

        HashSet<Integer> set = new HashSet<>();

        // Step 1: Insert all elements into HashSet
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        // Step 2: Find the starting point of each sequence
        for (int it : set) {

            if (!set.contains(it - 1)) {

                int count = 1;
                int x = it;

                // Step 3: Count consecutive elements
                while (set.contains(x + 1)) {
                    x = x + 1;
                    count++;
                }

                // Step 4: Update longest sequence
                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}