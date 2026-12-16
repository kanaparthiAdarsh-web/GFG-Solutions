/*
 * AnyPush — AI explanation
 * Problem: Euler Circuit and Path (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Approach:
 * Determines if an undirected graph has an Eulerian path or circuit using
 * degree parity and graph connectivity. By Euler's theorem, a valid circuit
 * requires all vertices with edges to have even degrees and all to lie in a
 * single connected component. A path allows exactly two odd-degree vertices.
 *
 * Complexity:
 * - Time: O(V + E) to check degrees and perform a single BFS connectivity traversal.
 * - Space: O(V) to maintain the visited array and BFS queue.
 *
 * Trade-offs:
 * Instead of running a full Hierholzer's algorithm to construct the actual path,
 * this approach checks only the necessary existence conditions. This is optimal
 * because the problem only asks for the boolean classification (0, 1, or 2),
 * avoiding the overhead of edge removal and stack management.
 *
 * Evolution:
 * A more naive attempt might use disjoint-set data structures or multiple
 * DFS traversals to verify connectivity, but a single flat-array BFS coupled
 * with degree counting bypasses recursion limits and minimizes object allocation.
 */

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int start = -1, odd = 0;

        for (int i = 0; i < n; i++) {
            int deg = adj.get(i).size();
            if (deg > 0 && start == -1) start = i;
            if ((deg & 1) == 1) odd++;
        }

        if (start == -1) 
            return 2;
        if (odd != 0 && odd != 2) 
            return 0;

        boolean[] vis = new boolean[n];
        int[] q = new int[n];
        int head = 0, tail = 0;

        vis[start] = true;
        q[tail++] = start;

        while (head < tail) {
            int u = q[head++];
            for (int v : adj.get(u))
                if (!vis[v]) {
                    vis[v] = true;
                    q[tail++] = v;
                }
        }

        for (int i = 0; i < n; i++)
            if (!adj.get(i).isEmpty() && !vis[i]) 
                return 0;

        return odd == 0 ? 2 : 1;
    }
}
