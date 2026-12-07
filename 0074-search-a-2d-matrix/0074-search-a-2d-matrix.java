class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix.length;
        int low = 0;
        int high = matrix.length - 1;
        while(low<=high){
            int mid = low + (high - low) / 2;
            if (target < matrix[mid][0]) {
                high = mid - 1;
            }else if (target > matrix[mid][matrix[0].length - 1]) {
                low = mid + 1;
            }
            else{
                int left = 0;
                int right = matrix[0].length - 1;
                while (left <= right) {
                    int row = mid;
                    int colMid = left + (right - left) / 2;

                if (matrix[row][colMid] == target) {
                    return true;
                }
                else if (matrix[row][colMid] < target) {
                    left = colMid + 1;
                }
                else {
                    right = colMid - 1;
                }
            }return false;
            }
        }
        return false;
    }
}