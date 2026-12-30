class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int left=0;
        int right=n-1;
        int sum=0;

        int left_max = Integer.MIN_VALUE;
        int right_max = Integer.MIN_VALUE;

        int[] lefts = new int[n];
        int[] rights = new int[n];

        while(left<n)
        {
            left_max = Math.max(height[left],left_max);
            lefts[left++] = left_max;
        }

        while(right>=0)
        {
            right_max = Math.max(height[right],right_max);
            rights[right--]=right_max;
        }

        int i=0;
        while(i<n)
        {
            if(lefts[i]>height[i] && rights[i]>height[i])
            {
                int min = Math.min(lefts[i],rights[i]);
                sum += min-height[i];
            }
            i++;
        }

        return sum;
    }
}
