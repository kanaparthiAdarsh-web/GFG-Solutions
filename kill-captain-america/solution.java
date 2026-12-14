/*
 * AnyPush — AI explanation
 * Problem: Reachable Rooms (GeeksforGeeks - Hard)
 * Approach: The solution models rooms and gates as a directed graph and uses depth-first and breadth-first traversals to identify the sink component. We track reachability using flattened adjacency lists (head/to/next arrays) to bypass Java object overhead.
 * Time Complexity: O(N + M), where N is rooms and M is gates, since each node and edge is visited a constant number of times.
 * Space Complexity: O(N + M) for the custom graph representation and traversal buffers, avoiding garbage collection pauses.
 * Trade-off: A naive object-based adjacency list with ArrayLists or HashSets would be cleaner to read, but incurs heavy boxing penalties and pointer-chasing overhead that frequently causes TLE on tight competitive programming limits.
 * Improvement: While flattening arrays drastically speeds up execution, the code is tightly coupled and complex; abstracting the graph representation into a reusable primitive CSR (Compressed Sparse Row) structure would improve readability without sacrificing performance.
 */

class Solution {
    int reachableRooms(int n, int gates[][]) {
        int m = gates.length;
        int[] headF = new int[n + 1];
        int[] headR = new int[n + 1];
        Arrays.fill(headF, -1);
        Arrays.fill(headR, -1);

        int[] toF = new int[m];
        int[] nextF = new int[m];
        int[] toR = new int[m];
        int[] nextR = new int[m];

        for (int i = 0; i < m; i++) {
            int u = gates[i][0];
            int v = gates[i][1];

            toF[i] = v;
            nextF[i] = headF[u];
            headF[u] = i;

            toR[i] = u;
            nextR[i] = headR[v];
            headR[v] = i;
        }

        boolean[] vis = new boolean[n + 1];
        int[] buf = new int[n];
        int[] cur = headR.clone();
        int cand = 1;

        for (int i = 1; i <= n; i++) {
            if (vis[i]) continue;
            int top = 0;
            vis[i] = true;
            buf[top++] = i;

            while (top > 0) {
                int u = buf[top - 1];
                int e = cur[u];
                if (e != -1) {
                    cur[u] = nextR[e];
                    int v = toR[e];
                    if (!vis[v]) {
                        vis[v] = true;
                        buf[top++] = v;
                    }
                } else {
                    cand = u;
                    top--;
                }
            }
        }

        Arrays.fill(vis, false);
        int head = 0, tail = 0;
        vis[cand] = true;
        buf[tail++] = cand;

        while (head < tail) {
            int u = buf[head++];
            for (int e = headR[u]; e != -1; e = nextR[e]) {
                int v = toR[e];
                if (!vis[v]) {
                    vis[v] = true;
                    buf[tail++] = v;
                }
            }
        }
        if (tail != n) 
            return 0;

        Arrays.fill(vis, false);
        head = 0;
        tail = 0;
        vis[cand] = true;
        buf[tail++] = cand;

        while (head < tail) {
            int u = buf[head++];
            for (int e = headF[u]; e != -1; e = nextF[e]) {
                int v = toF[e];
                if (!vis[v]) {
                    vis[v] = true;
                    buf[tail++] = v;
                }
            }
        }

        return tail;
    }
}
