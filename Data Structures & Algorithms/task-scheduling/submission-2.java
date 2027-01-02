class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character,Integer> map = new HashMap<>();

        for(char ch : tasks)
        {
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        PriorityQueue<Map.Entry<Character,Integer>> pq = new PriorityQueue<>
        (Comparator.comparingInt(Map.Entry<Character, Integer>::getValue).reversed());

        for(Map.Entry<Character,Integer> entry : map.entrySet())
        {
            pq.offer(entry);
        }

        int total = 0;
        while(!pq.isEmpty())
        {
            int i=0;
            Queue<Map.Entry<Character,Integer>> q = new LinkedList<>();
            
            while(i<=n && !pq.isEmpty())
            {
                Map.Entry<Character,Integer> u = pq.poll();
                u.setValue(u.getValue()-1);
                
                if(u.getValue()>0)
                    q.offer(u);
                i++;
            }

            while(!q.isEmpty())
            {
                pq.offer(q.poll());
            }
            
            if(pq.isEmpty())
                return total+i;
            total+=n+1;
            //System.out.println(total+" "+pq.peek().getKey());
        }
        return total;
    }
}
