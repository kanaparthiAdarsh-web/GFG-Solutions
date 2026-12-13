/*
 * AnyPush — AI explanation
 * Problem: Longest Cycle in Special Graph (GeeksforGeeks Hard)
 * Language: Java
 *
 * Core Idea:
 * In this special graph where every node has at most one outgoing edge,
 */

class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int[] vis = new int[n];
        int time = 1;
        int ans = -1;

        for (int i = 0; i < n; i++) {
            if (vis[i] != 0) continue;

            int startTime = time;
            int curr = i;

            while (curr != -1 && vis[curr] == 0) {
                vis[curr] = time++;
                ArrayList<Integer> nextList = adj.get(curr);
                curr = nextList.isEmpty() ? -1 : nextList.get(0);
            }

            if (curr != -1 && vis[curr] >= startTime)
                ans = Math.max(ans, time - vis[curr]);
        }

        return ans;
    }
}
