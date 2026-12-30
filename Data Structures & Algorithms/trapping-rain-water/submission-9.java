//Apart from monotonic stack approach this one uses O(1) space complexity

class Solution {
    public int trap(int[] height) {

        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;

        int sum = 0;

        while(left < right)
        {
            //since we are only concerned with the minimum of the left_max or right_max, thats why instead of maintaining two seperate arrys of left_max and right_max we can use directly two pointer approach and increment or decrement the one whose height is shorter
            if(height[left] <= height[right])
            {
                if(height[left] >= leftMax)
                    leftMax = height[left];
                else
                    sum += leftMax - height[left];

                left++;
            }
            else
            {
                if(height[right] >= rightMax)
                    rightMax = height[right];
                else
                    sum += rightMax - height[right];

                right--;
            }
        }

        return sum;
    }
}