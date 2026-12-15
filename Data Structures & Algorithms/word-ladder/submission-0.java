class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        
        if(!wordList.contains(endWord))
            return 0;
        
        Graph g = new Graph(wordList.size()+1);

        g.addVertex(beginWord);

        for(String s: wordList)
        {
            g.addVertex(s);
        }

        for(int j=0;j<wordList.size();j++)
        {
            if(isRelated(beginWord,wordList.get(j)))
            {
                g.addEdge(beginWord,wordList.get(j));
            }
        }
        
        for(int i=0;i<wordList.size();i++)
        {
            for(int j=i+1;j<wordList.size();j++)
            {
                if(isRelated(wordList.get(i),wordList.get(j)))
                {
                    g.addEdge(wordList.get(i),wordList.get(j));
                }
            }
        }

        return bfs(g,beginWord,endWord);

    }

    public int bfs(Graph g, String beginWord, String endWord)
    {
        HashMap<String, Integer> distance = new HashMap<>();
        
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);

        distance.put(beginWord,1);

        while(!q.isEmpty())
        {
            String u = q.poll();

            for(String w: g.getAdj().get(u))
            {
                if(!distance.containsKey(w))
                {
                    distance.put(w,distance.get(u)+1);
                    q.offer(w);
                }
            }
        }

        return distance.getOrDefault(endWord, 0);
    }

    public boolean isRelated(String a, String b)
    {
        int count=0;

        for(int i=0;i<a.length();i++)
        {
            if(a.charAt(i)!=b.charAt(i))
            {
                count++;
                if(count>1)
                    return false;
            }
        }
        return true;
    }
}
class Graph
{
    private int v;
    private HashMap<String, ArrayList<String>> adj = new HashMap<>();

    Graph(int v)
    {
        this.v=v;
    }

    void addVertex(String vertex) {
        adj.putIfAbsent(vertex, new ArrayList<>());
    }

    void addEdge(String u, String v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    HashMap<String, ArrayList<String>> getAdj()
    {
        return this.adj;
    }
}
