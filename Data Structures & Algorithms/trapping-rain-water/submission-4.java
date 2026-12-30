class Solution {
    public int trap(int[] height) {
        Stack<Integer> stack = new Stack<Integer>();

        int i=0;
        int sum=0;

        while(i<height.length)
        {
            while(!stack.isEmpty() && height[stack.peek()]<=height[i])
            {
                int val = stack.pop();
                
                if(stack.isEmpty())
                    break;
                    
                int left = stack.peek();
                int boundary = Math.min(height[i],height[left]);
                sum=sum + (i-left-1)*(boundary-height[val]);

                //System.out.println("i:" +i+"sum: "+sum);
            }

            stack.push(i++);
        }

        return sum;
    }
}
