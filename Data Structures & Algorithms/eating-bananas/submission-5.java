class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long k = Integer.MIN_VALUE;

        for(int i:piles)
        {
            k = Math.max(k,i);
        }
        
        if(h==piles.length)
            return (int)k;

        long left = 1;
        long right = k;

        while(left<=right)
        {
            long mid = left +(right-left)/2;
            long hours=0;

            for(int i:piles)
            {
                hours+=i/mid;
                if(i%mid!=0)
                    hours++;
            }
            if(hours<=h)
            {
                k=Math.min(k,mid);
                right=mid-1;
            }
            else
            {
                left=mid+1;
            }

        }

        return (int)k;
    }
}
