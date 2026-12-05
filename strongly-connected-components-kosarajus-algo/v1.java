/*
 * AnyPush — AI explanation
 * Problem: Count Strongly Connected Components (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Approach:
 * This solution finds strongly connected components using Tarjan's algorithm implemented iteratively via explicit arrays.
 * By maintaining discovery times, lowest reachable ancestors, and a helper stack, it identifies all SCCs in a single
 * DFS traversal.
 *
 * Complexity:
 * - Time Complexity: O(V + E) because every vertex and directed edge is visited a constant number of times.
 * - Space Complexity: O(V) due to the arrays used for tracking discovery times, recursion simulation, and the vertex stack.
 *
 * Why this approach:
 * While Kosaraju's algorithm requires two graph traversals (including graph reversal), Tarjan's approach achieves the
 * same goal in a single pass. Using an iterative design rather than recursion also eliminates the risk of Java
 * StackOverflowErrors on deep graphs.
 *
 * Trade-offs and learnings:
 * A naive brute-force or reachability check between all pairs would cost O(V^2(V + E)), which easily times out on
 * dense or large graphs. The primary drawback here is implementation complexity: manually flattening the DFS stack and
 * managing edge indices makes the code significantly harder to read and maintain than its clean, recursive equivalent.
 */

import java.util.*;

class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] disc = new int[n];
        int[] low = new int[n];
        boolean[] onStack = new boolean[n];
        Arrays.fill(disc, -1);

        int[] sccStack = new int[n];
        int[] dfsStack = new int[n];
        int[] edgeIdx = new int[n];
        int sccTop = 0;
        int timer = 0;
        int sccCount = 0;

        for (int start = 0; start < n; start++) {
            if (disc[start] != -1) 
                continue;

            disc[start] = low[start] = timer++;
            sccStack[sccTop++] = start;
            onStack[start] = true;

            int dfsTop = 0;
            dfsStack[dfsTop++] = start;

            while (dfsTop > 0) {
                int u = dfsStack[dfsTop - 1];
                ArrayList<Integer> neighbors = adj.get(u);
                int idx = edgeIdx[u];

                if (idx < neighbors.size()) {
                    edgeIdx[u] = idx + 1;
                    int v = neighbors.get(idx);

                    if (disc[v] == -1) {
                        disc[v] = low[v] = timer++;
                        sccStack[sccTop++] = v;
                        onStack[v] = true;
                        dfsStack[dfsTop++] = v;
                    } else 
                        if (onStack[v])
                            if (disc[v] < low[u])
                                low[u] = disc[v];
                } else {
                    dfsTop--;
                    if (dfsTop > 0) {
                        int parent = dfsStack[dfsTop - 1];
                        if (low[u] < low[parent])
                            low[parent] = low[u];
                    }
                    if (low[u] == disc[u]) {
                        sccCount++;
                        while (true) {
                            int w = sccStack[--sccTop];
                            onStack[w] = false;
                            if (w == u) 
                                break;
                        }
                    }
                }
            }
        }

        return sccCount;
    }
}
