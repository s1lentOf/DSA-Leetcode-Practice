/*
    My approach is to Depth-First-Search to copy each Node from the original graph. Additionally, I use HashMap to store references to the 
    new Nodes. For each Node from the original graph I:
        1. Create the new copy and put it to the map
        2. Iterate over its neighbors and repeat the step 1
        3. Update the list of neighbors for the copy Node

    Time Complexity: O(V + E), where V - the number of vertices in the graph, and E - the number of edges in the graph
    Space Complexity: O(V)
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;

        Map<Integer, Node> map = new HashMap<>();

        Node curr = new Node(node.val);
        map.put(curr.val, curr);

        helper(map, curr, node);

        return curr;
    }

    public void helper(Map<Integer, Node> map, Node copy, Node original) {
        for (Node neighbor : original.neighbors) {
            if (!map.containsKey(neighbor.val)) {
                Node temp = new Node(neighbor.val);
                map.put(neighbor.val, temp);
                helper(map, temp, neighbor);
            }

            copy.neighbors.add(map.get(neighbor.val));
        }
    }
}