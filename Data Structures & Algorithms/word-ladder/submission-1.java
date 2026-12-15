
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        // If endWord is not present, transformation is impossible.
        if (!wordList.contains(endWord))
            return 0;

        // Create a graph with one vertex for each word.
        // beginWord is an additional vertex if it is not already in wordList.
        Graph g = new Graph(wordList.size() + 1);

        g.addVertex(beginWord);

        for (String s : wordList) {
            g.addVertex(s);
        }

        // Connect beginWord with all words that differ by exactly one character.
        for (int j = 0; j < wordList.size(); j++) {
            if (isRelated(beginWord, wordList.get(j))) {
                g.addEdge(beginWord, wordList.get(j));
            }
        }

        // Compare every pair of words in wordList.
        // If two words differ by exactly one character, add an undirected edge.
        for (int i = 0; i < wordList.size(); i++) {
            for (int j = i + 1; j < wordList.size(); j++) {
                if (isRelated(wordList.get(i), wordList.get(j))) {
                    g.addEdge(wordList.get(i), wordList.get(j));
                }
            }
        }

        // Once the graph is constructed, BFS finds the shortest path.
        return bfs(g, beginWord, endWord);
    }

    public int bfs(Graph g, String beginWord, String endWord) {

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

            for (String w : g.getAdj().get(u)) {
                // Visit each vertex only once.
                if (!distance.containsKey(w)) {
                    distance.put(w, distance.get(u) + 1);
                    q.offer(w);
                }
            }
        }

        // Destination is unreachable.
        return 0;
    }

    public boolean isRelated(String a, String b) {

        int count = 0;

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                count++;

                // More than one differing character means no edge.
                if (count > 1)
                    return false;
            }
        }

        // IMPORTANT: Exactly one character must differ.
        return count == 1;
    }
}

class Graph {

    private int v;

    // Adjacency list: each word maps to its neighbouring words.
    private HashMap<String, ArrayList<String>> adj = new HashMap<>();

    Graph(int v) {
        this.v = v;
    }

    void addVertex(String vertex) {
        adj.putIfAbsent(vertex, new ArrayList<>());
    }

    // Undirected edge: both vertices are added to each other's adjacency list.
    void addEdge(String u, String v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    HashMap<String, ArrayList<String>> getAdj() {
        return this.adj;
    }
}
