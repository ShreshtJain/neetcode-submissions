class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int left = 0;
        int right = (m*n)-1;



        while(right>=left)
        {
            int mid = left+(right-left)/2;
            int y = mid%m;
            int x = mid/m;
            
            if(matrix[x][y]==target)
            {
                return true;
            }
            else if(target>matrix[x][y])
            {
                left = mid+1;
            }
            else
            {
                right = mid-1;
            }
        }
        
        return false;

    }
}