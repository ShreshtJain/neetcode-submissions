class Solution {
    public int findMin(int[] nums) {
        int right = nums.length-1;
        int left =0;
        int min = Integer.MAX_VALUE;
        
        while(left<=right)
        {
            int mid = right - (right-left)/2;

            if(nums[mid]<=nums[right])
            {
                right = mid-1;
            }
            else
            {
                left=mid+1;
            }
            min = Math.min(nums[mid],min);
        }

        return min;
    }
}
