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
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] inDegree = new int[n];

        for (int u = 0; u < n; u++)
            for (int v : adj.get(u))
                inDegree[v]++;

        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++)
            if (inDegree[i] == 0)
                queue.offer(i);

        int visited = 0;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            visited++;

            for (int next : adj.get(curr))
                if (--inDegree[next] == 0)
                    queue.offer(next);
        }

        return visited != n;
    }
}
