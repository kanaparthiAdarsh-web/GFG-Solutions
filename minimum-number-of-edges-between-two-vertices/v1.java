/*
 * AnyPush — AI explanation
 * This solution efficiently finds the minimum edges using Breadth-First Search (BFS). BFS is optimal for unweighted graphs as it explores layer by layer, guaranteeing the first path found to the target vertex is the shortest possible.
 *
 * Time Complexity: O(V + E) because each vertex and edge is processed at most once.
 * Space Complexity: O(V) for the distance array and BFS queue.
 *
 * BFS is the perfect fit here, simpler and faster than Dijkstra's (which handles weights). A naive Depth-First Search (DFS) would be suboptimal, requiring complex path tracking and potentially exponential time on cyclic graphs without extensive memoization, as it doesn't prioritize shortest paths. An early exit optimization is included once the target is reached.
 */

import java.util.*;

class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        if (u == v) return 0;

        int n = adj.size();
        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        ArrayDeque<Integer> queue = new ArrayDeque<>();
        dist[u] = 0;
        queue.offer(u);

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int next : adj.get(curr))
                if (dist[next] == -1) {
                    dist[next] = dist[curr] + 1;
                    if (next == v)
                        return dist[next];
                    queue.offer(next);
                }
        }
        return -1;
    }
}
