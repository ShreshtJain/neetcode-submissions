class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        int row_left = 0;
        int row_right = m-1;
        int col_left=0;
        int col_right = n-1;

        while(row_left<=row_right && col_left<=col_right)
        {
            int mid_row = row_left + (row_right-row_left)/2;
            int mid_col = col_left + (col_right-col_left)/2;

            if(matrix[mid_row][mid_col]==target)
                return true;
            
            if(matrix[mid_row][mid_col]>target)
            {
                if(mid_col==0)
                {
                    row_right=mid_row-1;
                    col_right=n-1;
                }
                else
                {
                    col_right=mid_col-1;
                }
            }
            else
            {
                if(mid_col==n-1)
                {
                    row_left=mid_row+1;
                    col_left=0;
                }
                else
                {
                    col_left=mid_col+1;
                }
            }
        }

        return false;
    }
}
