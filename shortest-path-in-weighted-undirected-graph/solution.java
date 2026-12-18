/*
 * AnyPush — AI explanation
 * (AnyPush: AI explanation unavailable — Failed to fetch)
 */

class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        int n = adj.size();
        int m = 1;
        for (ArrayList<ArrayList<Integer>> list : adj)
            m += list.size();

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        long[] heap = new long[m];
        int size = 0;

        dist[dest] = 0;
        heap[size++] = dest;

        while (size > 0) {
            long top = heap[0];
            long last = heap[--size];
            if (size > 0) {
                int p = 0;
                while (true) {
                    int l = (p << 1) + 1;
                    if (l >= size) 
                        break;
                    int r = l + 1;
                    int c = (r < size && heap[r] < heap[l]) ? r : l;
                    if (heap[c] >= last) 
                        break;
                    heap[p] = heap[c];
                    p = c;
                }
                heap[p] = last;
            }

            int d = (int) (top >>> 20);
            int u = (int) (top & 0xFFFFF);
            if (d != dist[u]) 
                continue;
            if (u == src) 
                break;

            for (ArrayList<Integer> e : adj.get(u - 1)) {
                int v = e.get(0);
                int nd = d + e.get(1);
                if (nd < dist[v]) {
                    dist[v] = nd;
                    long val = ((long) nd << 20) | v;
                    int idx = size++;
                    while (idx > 0) {
                        int par = (idx - 1) >>> 1;
                        if (heap[par] <= val) 
                            break;
                        heap[idx] = heap[par];
                        idx = par;
                    }
                    heap[idx] = val;
                }
            }
        }

        ArrayList<Integer> res = new ArrayList<>();
        if (dist[src] == Integer.MAX_VALUE) {
            res.add(-1);
            return res;
        }

        int u = src;
        res.add(u);
        while (u != dest) {
            int next = Integer.MAX_VALUE;
            int du = dist[u];
            for (ArrayList<Integer> e : adj.get(u - 1)) {
                int v = e.get(0);
                if (v < next && dist[v] != Integer.MAX_VALUE && e.get(1) + dist[v] == du)
                    next = v;
            }
            u = next;
            res.add(u);
        }

        return res;
    }
}
