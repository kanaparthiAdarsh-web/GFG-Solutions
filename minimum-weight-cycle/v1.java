/*
 * AnyPush — AI explanation
 * (AnyPush: AI explanation unavailable — Gemini error 503: {
 *   "error": {
 *     "code": 503,
 *     "message": "This model is currently experiencing high demand. Spikes in demand are usually temporary. Please try again later.",
 *     "status": "UNAVAILABLE"
 *   }
 * }
 * )
 */

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int INF = 100_000_000;
        int[][] g = new int[n][n];
        int[][] dist = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(g[i], INF);
            g[i][i] = 0;
        }

        int ans = INF;
        for (int u = 0; u < n; u++)
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);
                if (u == v)
                    ans = Math.min(ans, w);
                else 
                    if (u < v) {
                        if (g[u][v] != INF)
                            ans = Math.min(ans, g[u][v] + w);
                        if (w < g[u][v])
                        g[u][v] = g[v][u] = w;
                }
            }

        for (int i = 0; i < n; System.arraycopy(g[i], 0, dist[i], 0, n),i++);

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < k; i++) {
                if (g[i][k] == INF) 
                    continue;
                for (int j = i + 1; j < k; j++)
                    if (g[k][j] != INF && dist[i][j] != INF)
                        ans = Math.min(ans, dist[i][j] + g[i][k] + g[k][j]);
            }

            for (int i = 0; i < n; i++) {
                if (dist[i][k] == INF) 
                    continue;
                for (int j = 0; j < n; j++)
                    if (dist[i][k] + dist[k][j] < dist[i][j])
                        dist[i][j] = dist[i][k] + dist[k][j];
            }
        }

        return ans == INF ? -1 : ans;
    }
}
