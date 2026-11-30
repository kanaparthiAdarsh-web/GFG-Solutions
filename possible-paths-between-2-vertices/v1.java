/*
 * AnyPush — AI explanation
 * This solution counts paths using dynamic programming on a Directed Acyclic Graph (DAG). It employs Kahn's algorithm (topological sort) to process nodes in an order where all predecessors are handled first. The `ways` array stores counts from source `u` to each node. Upon processing `curr`, `ways[next]` for neighbors is updated by adding `ways[curr]`.
 *
 * Time complexity is O(V + E) due to linear traversal for in-degree calculation and the topological sort process. Space complexity is O(V + E) for storing in-degrees, the `ways` array, queue, and the adjacency list.
 *
 * This iterative DP approach is highly efficient and robust for DAGs, guaranteeing linear time performance and avoiding potential stack depth limits that a recursive DFS with memoization might encounter on deep graphs. A naive DFS without memoization would result in exponential time complexity by repeatedly exploring the same subpaths, making it infeasible for larger graphs.
 */

class Solution {
    private static final int MOD = 1_000_000_007;

    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int[] inDegree = new int[n];
        
        for (int i = 0; i < n; i++) {
            for (int next : adj.get(i)) {
                inDegree[next]++;
            }
        }

        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int[] ways = new int[n];
        ways[u] = 1;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            int currWays = ways[curr];

            for (int next : adj.get(curr)) {
                if (currWays > 0) {
                    ways[next] = (ways[next] + currWays) % MOD;
                }
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return ways[v];
    }
}
