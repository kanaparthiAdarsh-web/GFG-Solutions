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
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();
        int[] minWeight = new int[n];
        boolean[] inMST = new boolean[n];
        Arrays.fill(minWeight, Integer.MAX_VALUE);
        minWeight[0] = 0;

        int totalWeight = 0;
        for (int i = 0; i < n; i++) {
            int u = -1;
            for (int v = 0; v < n; v++)
                if (!inMST[v] && (u == -1 || minWeight[v] < minWeight[u]))
                    u = v;

            inMST[u] = true;
            totalWeight += minWeight[u];

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);
                if (!inMST[v] && w < minWeight[v])
                    minWeight[v] = w;
            }
        }

        return totalWeight;
    }
}
