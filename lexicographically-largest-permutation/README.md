# Largest Permutation with Corner InsertionsSolved
> GeeksforGeeks · Easy · [problem](https://www.geeksforgeeks.org/problems/lexicographically-largest-permutation/1)

## 📝 Problem

> Given an array arr[] of positive integers, construct a result array with the lexicographically largest possible permutation and the following conditions.
>
> Result array is initially empty.
> Process the elements of arr[] from left to right.
> For each processed element of arr[], insert it either at the beginning or at the end of the result array.
>
> Examples:
>
> Input: arr[] = [3, 1, 2, 4]
> Output: [4, 3, 1, 2]
> Explanation: Insert 3 into the empty array. Append 1 and 2 at the end, then insert 4 at the beginning to obtain the lexicographically largest permutation.
>
> Input: arr[] = [2, 5, 1, 7, 3]
> Output: [7, 5, 2, 1, 3]
> Explanation: Insert 2 at the beginning, followed by 5 and 7 at the beginning. Append 1 and 3 at the end to obtain the lexicographically largest permutation.
>
> Input: arr[] = [1, 2, 3, 4]
> Output: [4, 3, 2, 1]
> Explanation: Insert each element at the beginning to obtain the lexicographically largest permutation.

AnyPush tracked this solution across **1 step**.

## Journey
1. **Step 1 · first solve** _(2026-12-23)_  
   The problem asks us to build the lexicographically largest permutation by processing elements sequentially and inserting each either at the front or the back of

> ✅ **Merged** — the per-step files were collapsed into `solution.java`. The journey above is the kept record.

## Current solution
See [`solution.java`](./solution.java).
