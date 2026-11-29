# Find The Kth Smallest Sum Of A Matrix With Sorted Rows

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Binary Search` `Heap (Priority Queue)` `Matrix`  
**Time:** O(m \cdot K \cdot \log K \cdot \min(n, K)  
**Space:** O(K)

---

## Solution (java)

```java
class Solution {
    public int kthSmallest(int[][] mat, int k) {
        int m = mat.length;
        int n = Math.min(mat[0].length,k);
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());// max bahar nikaalna hai, kyuki min store krne hai. k size ki hogi tb jo answer hai to .peek() se aajayega.
        pq.add(0);
        for(int[] row :mat){ // jo bhi k smallest sums honge pichhle run ke 
            PriorityQueue<Integer> nextPq = new PriorityQueue<>(Collections.reverseOrder());
            for(int sum : pq){
                for(int i=0;i<n;i++){
                    int newSum = sum + row[i];
                    nextPq.add(newSum);
                    if(nextPq.size() > k) nextPq.poll();
                }
            }
            pq = nextPq;
        }
        return pq.poll();
    }
}
```

---

---
## Quick Revision
Finds the K-th smallest sum obtained by choosing one element from each row of a matrix with sorted rows.
Iterates row by row, maintaining a max-heap of the top K smallest possible combination sums at each step.

## Intuition
The "aha moment" is realizing that we can combine rows iteratively. If we already know the K smallest sums for the first $i$ rows, we can generate all possible combinations by adding each element of the $(i+1)$-th row to these existing sums. Since we only ever care about the $K$ smallest sums overall, we can use a max-heap of size $K$ to discard any sum larger than the current $K$-th smallest sum during the generation process. Furthermore, since each row is sorted, we only need to consider up to the first $K$ elements of each row.

## Algorithm
1. Initialize dimensions: let $m$ be the number of rows, and limit the columns to consider per row to $n = \min(\text{mat}[0].\text{length}, k)$ because any element beyond index $k$ will definitely exceed the $k$-th smallest sum.
2. Initialize a max-priority queue `pq` containing a single initial sum of `0`.
3. Loop through each `row` in the matrix `mat`.
4. Create a temporary max-priority queue `nextPq` to store the combined sums for the current step.
5. For every accumulated `sum` currently in `pq`, iterate through the first `n` elements of the current `row`.
6. Calculate `newSum = sum + row[i]` and add it to `nextPq`.
7. If `nextPq` exceeds size $K$, poll the largest element to maintain only the $K$ smallest sums.
8. After finishing the inner loops for the current row, update `pq = nextPq`.
9. Once all rows are processed, return the top element of `pq` (using `pq.poll()`), which represents the K-th smallest sum.

## Concept to Remember
- Iterative combination generation using heaps.
- Bounding the search space by $K$ (only considering up to the $K$-th element of sorted rows).
- Utilizing a max-heap of fixed size $K$ to track the smallest $K$ elements dynamically.

## Common Mistakes
- Forgetting to limit the column traversal to $\min(\text{mat}[0].\text{length}, k)$, which drastically hurts performance.
- Using a min-heap instead of a max-heap when trying to keep only the top $K$ smallest elements (a max-heap efficiently drops the largest of the $K+1$ elements).
- Not resetting or using a fresh priority queue for each row's combinations.
- Failing to handle matrix constraints correctly (e.g., empty rows or single-element matrices).

## Complexity Analysis
- Time: $O(m \cdot K \cdot \log K \cdot \min(n, K))$ - We iterate over $m$ rows, combine up to $K$ existing sums with up to $K$ elements per row, and perform heap insertions taking $O(\log K)$ time.
- Space: $O(K)$ - The priority queues never store more than $K$ elements at any given time.

## Commented Code
```java
class Solution {
    public int kthSmallest(int[][] mat, int k) {
        // Get the total number of rows in the matrix
        int m = mat.length;
        // Limit columns to consider to min of column count or k, since elements beyond k are too large
        int n = Math.min(mat[0].length, k);
        // Max-heap to keep track of the k smallest sums (largest of the k elements sits at the top)
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        // Base case: starting sum before picking any elements is 0
        pq.add(0);
        // Iterate through each row of the matrix one by one
        for(int[] row : mat) { 
            // Temporary max-heap to store the newly generated sums for this row
            PriorityQueue<Integer> nextPq = new PriorityQueue<>(Collections.reverseOrder());
            // Combine each existing valid sum with elements from the current row
            for(int sum : pq) {
                // Only loop up to n elements because the row is sorted
                for(int i = 0; i < n; i++) {
                    // Form a new combined sum
                    int newSum = sum + row[i];
                    // Push the new sum into the temporary heap
                    nextPq.add(newSum);
                    // If heap size exceeds k, remove the largest element to keep only the k smallest
                    if(nextPq.size() > k) nextPq.poll();
                }
            }
            // Move to the next row by updating pq with the newly computed k smallest sums
            pq = nextPq;
        }
        // The top of the max-heap now holds the k-th smallest sum
        return pq.poll();
    }
}
```

## Interview Tips
- Explain the significance of the sorted rows early; it justifies why we only check up to index $K$.
- Discuss alternative approaches, such as binary search on the value range, and compare their time and space trade-offs with the heap approach.
- Clearly state why a max-heap of size $K$ is optimal for keeping the $K$ smallest elements.

## Revision Checklist
- [ ] Understand why matrix row sorting is critical for bounding iterations.
- [ ] Know how to use a max-heap to maintain the $K$ smallest elements.
- [ ] Trace the combination step for a small $2 \times 2$ matrix.
- [ ] Analyze the time and space complexity clearly.

## Similar Problems
- Kth Smallest Element in a Sorted Matrix
- Find in Sorted Matrix II
- K Pairs with Smallest Sums

## Tags
`Array` `Binary Search` `Heap (Priority Queue)` `Matrix`
