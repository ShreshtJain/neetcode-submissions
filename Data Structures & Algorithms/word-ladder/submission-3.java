
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        // If endWord is not present, transformation is impossible.
        if (!wordList.contains(endWord))
            return 0;

        // Once the graph is constructed, BFS finds the shortest path.
        return bfs(beginWord, endWord, wordList);
    }

    public int bfs(String beginWord, String endWord, List<String> wordList) {

        // Stores the minimum number of words required to reach each vertex.
        HashMap<String, Integer> distance = new HashMap<>();

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);

        // Start with 1 because the sequence includes beginWord itself.
        distance.put(beginWord, 1);

        while (!q.isEmpty()) {
            String u = q.poll();

            // We have reached the destination. No need to explore further.
            if (u.equals(endWord))
                return distance.get(u);
            
            generateAllPossibilities(u,wordList,q,distance);
        }

        // Destination is unreachable.
        return 0;
    }

    public void generateAllPossibilities(String a, List<String> wordList,Queue<String> q,HashMap<String, Integer> distance)  
    {
        for (int i = 0; i < a.length(); i++) {
            
            char[] arr = a.toCharArray();

            for(char j='a';j<='z';j++)
            {
                if (a.charAt(i) == j) 
                    continue;

                    arr[i] = j;
                    String next = new String(arr);

                    if(wordList.contains(next) && !distance.containsKey(next))
                    {
                        distance.put(next, distance.get(a) + 1);
                        q.offer(next);
                    }
            }
        }
    }
}
