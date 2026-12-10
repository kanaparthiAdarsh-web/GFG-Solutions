# Shortest Cycle
> GeeksforGeeks · Hard · [problem](https://www.geeksforgeeks.org/problems/shortest-cycle/1)

## 📝 Problem

> Given an undirected graph with V vertices numbered from 0 to V-1, represented by a 2D adjacency list adj[][], where adj[i] contains all vertices adjacent to vertex i.
>
> Find the length of the shortest cycle in the graph. If the graph does not contain any cycle, return -1.
>
> Note: A cycle is a path that starts and ends at the same vertex without repeating any edge or vertex (except the start/end vertex). The shortest cycle is the one with the minimum number of edges.
>
> Examples:
>
> Input: adj[][] = [[5, 6], [5, 6, 4], [6, 3], [2, 4], [3, 1], [0, 1], [0, 1, 2]]
>
> Output: 4
> Explanation: Possible cycles are:
> 0 -> 5 -> 1 -> 6 -> 0 (length = 4)
> 1 -> 4 -> 3 -> 2 -> 6 -> 1 (length = 5)
> The smallest one is 0 -> 5 -> 1 -> 6 -> 0, with length 4.
> Input: adj[][] = [[5, 6], [2, 4, 5, 6], [1, 6, 3], [2, 4], [1, 3], [0, 1], [0, 1, 2]]
>
> Output: 3
> Explanation: Possible cycles include:
> 1 -> 2 -> 6 -> 1 (length = 3)
> 1 -> 2 -> 3 -> 4 -> 1 (length = 4)
> 0 -> 5 -> 1 -> 6 -> 0 (length = 4)
> The smallest one is 1 -> 2 -> 6 -> 1, with length 3.

AnyPush tracked this solution across **1 step**.

## Journey
1. **Step 1 · first solve** _(2026-12-10)_  
   Problem: Shortest Cycle (GeeksforGeeks, Hard)

> ✅ **Merged** — the per-step files were collapsed into `solution.java`. The journey above is the kept record.

## Current solution
See [`solution.java`](./solution.java).
