/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null)
            return null;
            
        HashMap<Node,Node> map = new HashMap<>();
        map.put(node, new Node(node.val));
        
        dfs(node,map);

        return map.get(node);
    }

    void dfs(Node node, HashMap<Node,Node> map)
    {

        for(Node w: node.neighbors)
        {

            if(map.containsKey(w))
            {
                map.get(node).neighbors.add(map.get(w));
            }
            else
            {
                Node newNode = new Node(w.val);
                map.get(node).neighbors.add(newNode);
                map.put(w, newNode);
                dfs(w,map);
            }
        }
    }
}