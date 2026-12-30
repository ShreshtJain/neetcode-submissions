class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] answer= new int[nums.length];
        int prefix=nums[0];
        answer[0] = 1;

        for(int i=1;i<nums.length;i++)
        {
            answer[i]=prefix;
            prefix*=nums[i];
        }

        int suffix=nums[nums.length-1];

        for(int i=nums.length-2;i>=0;i--)
        {
            answer[i]*=suffix;
            suffix*=nums[i];
        }

        return answer;
    }
}  
