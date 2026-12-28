class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int l = 0, r = m;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (matrix[mid][n-1] >= target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        int row = l < m ? l : 0;
        l = 0;
        r = n;
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (matrix[row][mid] >= target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        return l < n ? matrix[row][l] == target : false;
    }
}
