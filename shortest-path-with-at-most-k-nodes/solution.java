/*
 * AnyPush — AI explanation
 * Problem: Shortest Path with at most k Edges / Nodes (GeeksforGeeks)
 * Approach: Modified Bellman-Ford algorithm utilizing a level-by-level relaxation strategy.
 * Instead of running for V-1 iterations, we strictly limit the outer loop to k+1 iterations
 * to guarantee we only consider paths containing at most k edges.
 * Time Complexity: O(k * E) because we iterate through all edges exactly k+1 times.
 * Space Complexity: O(V) by maintaining a single-dimensional distance array cloned per iteration.
 * Why this approach: It cleanly adapts standard dynamic programming states to a tight edge-count constraint
 * without the overhead of full state-space search (like BFS with node pairs).
 * Learning note: A naive DFS or Dijkstra with a state of (node, edge_count) would risk exponential
 * branching or redundant priority queue updates; anchoring on Bellman-Ford's edge-based iterations keeps
 * the transition logic dead simple, though adding early exit via the 'updated' flag handles cases where
 * the graph stabilizes well before reaching k steps.
 */

class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        int INF = 1_000_000_000;
        int[] dist = new int[V];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int i = 0; i <= k; i++) {
            int[] next = dist.clone();
            boolean updated = false;
            for (int[] e : edges) {
                int u = e[0];
                int v = e[1];
                int w = e[2];
                if (dist[u] != INF && dist[u] + w < next[v]) {
                    next[v] = dist[u] + w;
                    updated = true;
                }
            }
            dist = next;
            if (!updated) 
                break;
        }

        return(dist[dst] == INF ? -1 : dist[dst]);
    }
}
