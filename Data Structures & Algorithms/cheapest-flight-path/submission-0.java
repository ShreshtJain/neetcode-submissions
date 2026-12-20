class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<ArrayList<int[]>>();
        int[] distance = new int[n];
        Arrays.fill(distance,Integer.MAX_VALUE);

        for(int i=0;i<n;i++)
        {
            adj.add(new ArrayList<>());
        }

        for(int [] flight: flights)
        {
            int u = flight[0];
            int v = flight[1];
            int w = flight[2];

            adj.get(u).add(new int[]{v,w});
        }

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{src,0});
        q.offer(null);

        distance[src] = 0;

        while(!q.isEmpty())
        {
            if(k<0)
                break;
            
            int[] arr = q.poll();

            if(arr==null)
            {
                if(q.isEmpty())
                    break;
                
                q.offer(null);
                k--;
                continue;
            } 

            int u = arr[0];
            int w = arr[1];

            for(int[] neighbor: adj.get(u))
            {
                int neighborI = neighbor[0];
                int neighborW = neighbor[1];
                int newD = neighborW+w;
                
                if(distance[neighborI]>newD)
                {
                    distance[neighborI]=newD;
                    q.offer(new int[]{neighborI,newD});
                }
                
            }
        }
        return distance[dst]==Integer.MAX_VALUE?-1:distance[dst];
    }
}
