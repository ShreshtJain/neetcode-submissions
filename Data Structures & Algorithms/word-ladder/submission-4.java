
class Solution {

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        // Convert List into HashSet for faster word lookup.
        // List.contains() takes O(N * L) in the worst case because
        // it compares strings one by one.
        // HashSet.contains() takes O(L) on average for String hashing/comparison.
        HashSet<String> words = new HashSet<>(wordList);

        // If endWord does not exist, transformation is impossible.
        if (!words.contains(endWord))
            return 0;

        return bfs(beginWord, endWord, words);
    }

    public int bfs(String beginWord, String endWord, HashSet<String> words) {

        // Stores the minimum number of words required to reach each word.
        // Also acts as the visited set, avoiding duplicate processing.
        HashMap<String, Integer> distance = new HashMap<>();

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);

        // Sequence includes beginWord, hence initial distance is 1.
        distance.put(beginWord, 1);

        while (!q.isEmpty()) {

            String u = q.poll();

            // BFS guarantees this is the shortest transformation sequence.
            // Return immediately instead of exploring unnecessary vertices.
            if (u.equals(endWord))
                return distance.get(u);

            // Generate neighbours dynamically instead of building
            // and storing the entire graph's adjacency list beforehand.
            generateAllPossibilities(u, words, q, distance);
        }

        // Destination is unreachable.
        return 0;
    }

    public void generateAllPossibilities(
        String a,
        HashSet<String> words,
        Queue<String> q,
        HashMap<String, Integer> distance
    ) {

        // Convert current word into a mutable character array.
        char[] arr = a.toCharArray();

        // Change one character at a time.
        for (int i = 0; i < arr.length; i++) {

            // Preserve the original character so it can be restored.
            char original = arr[i];

            // Try every lowercase English alphabet character.
            for (char j = 'a'; j <= 'z'; j++) {

                // No need to replace a character with itself.
                if (original == j)
                    continue;

                arr[i] = j;

                // Construct a possible neighbouring word.
                String next = new String(arr);

                // Check if the generated word exists and hasn't been visited.
                if (words.contains(next) && !distance.containsKey(next)) {

                    // Current distance + 1 gives the neighbour's distance.
                    distance.put(next, distance.get(a) + 1);
                    q.offer(next);
                }
            }

            // Restore original character before moving to next position.
            arr[i] = original;
        }
    }
}

/*
    TIME COMPLEXITY:

    Let:
    N = Number of words in wordList.
    L = Length of each word.
    26 = Number of lowercase English characters.

    For every word processed by BFS:

    1. We iterate through all L character positions.
    2. For each position, we try 26 possible characters.
    3. Creating a new String and hashing it costs O(L).

    Therefore, generating and checking neighbours for one word:
        O(26 * L * L) = O(26 * L^2)

    In the worst case, BFS processes N words:
        O(26 * N * L^2)

    Since 26 is constant:
        O(N * L^2)

    SPACE COMPLEXITY:

    HashSet stores N words: O(N * L)
    Distance map stores at most N + 1 words: O(N * L)
    Queue stores at most N + 1 words: O(N * L)

    Overall auxiliary space:
        O(N * L)


    WHY THE EXPLICIT GRAPH APPROACH CAN TLE:

    In the previous approach, we compared every pair of words
    to construct the adjacency list.

    Number of pairs = O(N^2)
    Each comparison examines up to L characters.

    Graph construction = O(N^2 * L)

    Additionally, we stored all edges, requiring up to O(N^2) space.

    This approach avoids that expensive graph construction.

    Instead, it generates only possible neighbours of the
    currently processed word and checks their existence in a HashSet.

    IMPORTANT:
    This approach is still worst-case O(N * L^2).
    It is more efficient than explicit graph construction for
    typical Word Ladder constraints, but can still be improved
    using Bidirectional BFS.
*/
