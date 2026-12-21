class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;
        int left = 0, right = row * col - 1;

        while(left <= right) {
            int mid = left + (right - left) / 2;
            int r = mid / col;
            int c = mid % col;

            if(matrix[r][c] == target) {
                return true;
            }
            if(matrix[r][c] > target) {
                right = mid - 1;
            }else {
                left = mid + 1;
            }
        }

        return false;
    }
}
