/*
 * AnyPush — AI explanation
 * Problem: Graph is Tree or Not (GeeksforGeeks, Medium)
 * Approach:
 * To determine if an undirected graph with V vertices and given edges forms a
 * valid tree, we use Disjoint Set Union (DSU) combined with a structural check.
 * First, any tree with V vertices must have exactly V - 1 edges; failing this
 * prerequisite immediately rejects the graph. Next, we process each edge and use
 * DSU with path compression and union by size to detect cycles. If an edge connects
 * two vertices that already belong to the same connected component, a cycle exists,
 * and it is not a tree.
 *
 * Complexity:
 * Time Complexity: O(V + E * alpha(V)) because we process E edges with nearly
 * constant-time DSU operations bounded by the inverse Ackermann function.
 * Space Complexity: O(V) to maintain the parent and size arrays for the V vertices.
 *
 * Why this approach:
 * DSU is ideal here because it processes edge additions and connectivity queries
 * online with minimal overhead, avoiding the recursion stack limits and complex
 * state management of standard DFS/BFS traversals.
 *
 * A more naive attempt would have relied on a full DFS/BFS traversal to check both
 * connectivity and acyclicity, which requires building an adjacency list and risks
 * stack overflow on deep graphs. While DFS is conceptually straightforward, DSU
 * handles the cycle-detection and component-merging in a single, flatter, and more
 * memory-efficient pass.
 */

class Solution {
    public boolean isTree(int V, int[][] edges) {
        if (edges.length != V - 1) 
            return false;

        int[] parent = new int[V];
        int[] size = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (int[] e : edges) {
            int u = find(parent, e[0]);
            int v = find(parent, e[1]);
            if (u == v) return false;
            if (size[u] < size[v]) {
                parent[u] = v;
                size[v] += size[u];
            } else {
                parent[v] = u;
                size[u] += size[v];
            }
        }

        return true;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
