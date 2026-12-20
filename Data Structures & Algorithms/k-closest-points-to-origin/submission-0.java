class Solution {
    public int[][] kClosest(int[][] points, int k) {
PriorityQueue<double[]> pq = new PriorityQueue<double[]>(
    Comparator.comparingDouble((double[] a) -> a[2]).reversed()
);
        
        for(int[] point : points)
        {
            double distance = Math.sqrt((point[0]*point[0])+(point[1]*point[1]));
            pq.offer(new double[]{point[0], point[1],distance});

            if(pq.size()>k)
            {
                pq.poll();
            }
        }
        int[][] result = new int[k][2];
        int index = 0;

        while(!pq.isEmpty())
        {
            double[] arr = pq.poll();
            result[index++] = new int[]{(int)arr[0],(int)arr[1]};
        }


    return result;
    }
}
