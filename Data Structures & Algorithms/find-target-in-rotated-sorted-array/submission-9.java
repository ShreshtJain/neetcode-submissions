class Solution {
    int[] nums;
    int target;

    public int search(int[] nums, int target) {
        this.nums = nums;
        this.target=target;
        return binarySearch(0,nums.length-1);
    }

    int binarySearch(int left, int right)
    {
        int mid = left+ (right-left)/2;
        
        if(left<=right)
        {
            if(nums[mid]==target)
            {
                return mid;
            }

            //normal array
            if(nums[mid]<=nums[right] && nums[mid]>=nums[left])
            {
                if(nums[mid]>target)
                    right=mid-1;
                else
                    left=mid+1;
            }
            //rotated array mid>left&right
            else if(nums[mid]>=nums[right] && nums[mid]>=nums[left])
            {
                if(target>nums[mid] || target<=nums[right])
                {
                    left=mid+1;
                }
                else if(target<nums[mid] && target>=nums[left])
                {
                    right=mid-1;
                }
                else
                {
                    return -1;
                }
            }
            //rotated array mid<left,right
            else
            {
                if(target<nums[mid]|| target>=nums[left])
                {
                    right=mid-1;
                }
                else if(target>nums[mid] && target<=nums[right])
                {
                    left=mid+1;
                }
                else
                {
                    return -1;
                }

            }
            return binarySearch(left,right);
        }
        return -1;
    }
}
