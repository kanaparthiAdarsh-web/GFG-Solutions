/*
 * AnyPush — AI explanation
 * Problem: Graph Diameter (GeeksforGeeks, Medium)
 * Language: Java
 *
 * Approach: Uses the classic two-pass
 */

class Solution {
    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] q = new int[n];
        int[] dist = new int[n];
        int far = 0;

        for (int pass = 0; pass < 2; pass++) {
            Arrays.fill(dist, -1);
            int head = 0, tail = 0;
            q[tail++] = far;
            dist[far] = 0;

            while (head < tail) {
                int u = q[head++];
                far = u;
                for (int v : adj.get(u))
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        q[tail++] = v;
                    }
            }
        }

        return dist[far];
    }
}
