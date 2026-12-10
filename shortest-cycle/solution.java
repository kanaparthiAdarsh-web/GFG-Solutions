/*
 * AnyPush — AI explanation
 * Problem: Shortest Cycle (GeeksforGeeks, Hard)
 * Language: Java
 *
 * Approach:
 * Finds the shortest cycle in an unweighted graph by running a Breadth-First Search (BFS)
 * from every vertex. In an unweighted graph, the first time we encounter an already-visited
 * neighbor that is not the direct parent, it forms the shortest cycle passing through that vertex.
 * Pruning further search once dist[u] * 2 + 1 >= ans drastically cuts down redundant work.
 *
 * Complexity:
 * - Time: O(V * (V + E)), since we run BFS from each of the V vertices.
 * - Space: O(V) for the distance, parent, and flat array-based queue per traversal.
 *
 * Trade-offs:
 * Running BFS from every node is optimal for general sparse graphs, avoiding the heavy
 * matrix multiplication overhead of Floyd-Warshall. A naive DFS-based cycle detection
 * would explore unnecessarily deep paths without guaranteeing minimum length on the first hit.
 *
 * Improvement:
 * While array recycling avoids object creation overhead, memory can be further optimized
 * by sharing visited tracking structures globally, though the current overhead is negligible
 * for standard competitive programming constraints.
 */

class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;
        int[] dist = new int[n];
        int[] parent = new int[n];
        int[] queue = new int[n];

        for (int start = 0; start < n; start++) {
            Arrays.fill(dist, -1);
            int head = 0, tail = 0;
            dist[start] = 0;
            parent[start] = -1;
            queue[tail++] = start;

            while (head < tail) {
                int u = queue[head++];
                if (dist[u] * 2 + 1 >= ans) break;

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        queue[tail++] = v;
                    } else 
                        if (v != parent[u]) {
                            int len = dist[u] + dist[v] + 1;
                            if (len < ans) 
                                ans = len;
                    }
                }
            }

            if (ans == 3) 
                return 3;
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
