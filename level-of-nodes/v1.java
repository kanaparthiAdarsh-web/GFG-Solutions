/*
 * AnyPush — AI explanation
 * Problem: Level of Node (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Core Idea:
 * We use Breadth-First Search (BFS) starting from the root node (0) to find the shortest path to target node x.
 * By maintaining a distance array and processing nodes level by level using a primitive array queue, we ensure
 * we reach node x at the minimum possible depth.
 *
 * Complexity:
 * - Time Complexity: O(V + E) because every vertex and edge is visited at most once during the traversal.
 * - Space Complexity: O(V) to store the visited distances and the BFS queue arrays.
 *
 * Why This Approach:
 * BFS is optimal for unweighted graph shortest-path problems. Using flat primitive arrays (head/tail pointers)
 * instead of Java's LinkedList or ArrayDeque avoids boxing overhead and iterator allocation, keeping memory
 * tight and execution fast.
 *
 * Trade-offs & Learning:
 * A naive DFS approach would explore paths blindly and might wander deep down the wrong branch before finding x,
 * requiring a post-processing step to find the minimum depth. BFS naturally guarantees the first time we hit x
 * is its shallowest level, aborting early without wasting cycles.
 */

class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        if (x == 0) 
            return 0;

        int n = adj.size();
        int[] q = new int[n];
        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        int head = 0, tail = 0;
        dist[0] = 0;
        q[tail++] = 0;

        while (head < tail) {
            int u = q[head++];
            int nextDist = dist[u] + 1;
            for (int v : adj.get(u))
                if (dist[v] == -1) {
                    if (v == x) 
                        return nextDist;
                    dist[v] = nextDist;
                    q[tail++] = v;
                }
        }

        return -1;
    }
}
