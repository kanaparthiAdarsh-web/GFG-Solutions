# Count Paths Between Two Vertices
> GeeksforGeeks · Medium · [problem](https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1)

## 📝 Problem

> Given a Directed Acyclic Graph (DAG) with V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][], where adj[i] contains all vertices reachable from vertex i through a directed edge.
>
> You are also given two vertices u and v, count the total number of distinct paths from vertex u to vertex v. If no path exists between vertex u and vertex v, return 0.
>
>
> Note: Since the number of distinct paths can be very large, return modulo 109 + 7.
>
> Examples:
>
> Input: adj[][] = [[1, 2, 4], [3, 4], [4], [2], []], u = 0, v = 4
> Output: 4
> Explanation:
>
> There are 4 paths from 0 to 4.
> 0 -> 4
> 0 -> 1 -> 4
> 0 -> 2 -> 4
> 0 -> 1 -> 3 -> 2 -> 4.
>
> Input: adj[][] = [[1, 3], [2, 3], [3], []], u = 0, v = 3
> Output: 3
> Explanation:
>
> There are 3 paths from 0 to 3.
> 0 -> 3
> 0 -> 1 -> 3
> 0 -> 1 -> 2 -> 3.

AnyPush tracked this solution across **1 step**.

## Journey
1. **Step 1 · first solve** _(2026-11-30)_  
   This solution counts paths using dynamic programming on a Directed Acyclic Graph (DAG). It employs Kahn's algorithm (topological sort) to process nodes in an or

> ✅ **Merged** — the per-step files were collapsed into `solution.java`. The journey above is the kept record.

## Current solution
See [`solution.java`](./solution.java).
