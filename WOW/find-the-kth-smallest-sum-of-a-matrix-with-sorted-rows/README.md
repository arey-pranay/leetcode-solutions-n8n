# Find The Kth Smallest Sum Of A Matrix With Sorted Rows

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Binary Search` `Heap (Priority Queue)` `Matrix`  
**Time:** O(m \cdot k \cdot \min(n, k)  
**Space:** O(k)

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
Finds the K-th smallest sum obtained by choosing one element from each row of a matrix.
Solved using a max-heap to maintain the smallest $K$ subset sums iteratively across rows.

## Intuition
The "aha moment" comes from realizing that instead of generating all $N^M$ possible combinations, we can compute the possible sums row by row. When combining the existing collection of possible sums with a new row, we only ever need to keep track of the $K$ smallest sums at any point. By using a max-heap of size bounded by $K$, we can discard any sum larger than the current $K$-th smallest sum, keeping our time and space complexity manageable.

## Algorithm
1. Initialize a max-priority queue containing a single element `0`, representing the base sum.
2. Iterate through each row of the matrix.
3. For each existing sum in the current priority queue and each element in the current row (up to $K$), compute the `newSum`.
4. Add the `newSum` to a temporary max-priority queue.
5. If the size of the temporary priority queue exceeds $K$, remove the largest element using `poll()` to maintain only the $K$ smallest sums.
6. After processing the row, replace the old priority queue with the temporary one.
7. Repeat for all rows, and finally return the top element of the priority queue, which is the $K$-th smallest sum.

## Concept to Remember
- **Bounded Heap Pattern**: Using a max-heap of fixed size $K$ to find the smallest $K$ elements from a much larger combinatorial space.
- **Iterative Combination**: Building solutions incrementally by combining existing results with new inputs row-by-row.
- **Search Space Pruning**: Bounding the inner loop to $\min(\text{cols}, K)$ because elements beyond index $K$ in a sorted row will definitely exceed the $K$-th smallest possible sum.

## Common Mistakes
- Failing to limit the inner loop to $\min(n, k)$, which blows up the time complexity unnecessarily when columns are very large.
- Forgetting to prune the max-heap when its size exceeds $K$, leading to memory limit or time limit excesses.
- Using a min-heap instead of a max-heap when trying to keep the smallest $K$ elements (a max-heap efficiently evicts the largest of the small elements).
- Not handling the base case where $K$ is larger than the total number of combinations correctly.

## Complexity Analysis
- Time: $O(m \cdot k \cdot \min(n, k) \log k)$ - We iterate through $m$ rows, combine up to $k$ existing sums with up to $\min(n, k)$ elements per row, and perform heap operations of size $k$.
- Space: $O(k)$ - The priority queues never store more than $k + 1$ elements at any given time.

## Commented Code
```java
class Solution {
    public int kthSmallest(int[][] mat, int k) {
        // Get the total number of rows in the matrix
        int m = mat.length;
        // Limit the number of columns to consider to min(n, k) because elements > k cannot form the top k sums
        int n = Math.min(mat[0].length, k);
        // Initialize a max-heap to keep track of the k smallest sums (max element stays at the top for easy eviction)
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        // Add the initial base sum of 0 to start our combination process
        pq.add(0);
        // Iterate through each row of the matrix one by one
        for (int row : mat) {
            // Create a temporary max-heap for the next layer of row combinations
            PriorityQueue<Integer> nextPq = new PriorityQueue<>(Collections.reverseOrder());
            // Iterate through all accumulated sums from previous rows
            for (int sum : pq) {
                // Iterate through the elements of the current row (bounded by n)
                for (int i = 0; i < n; i++) {
                    // Form a new sum by adding the current row element to the existing sum
                    int newSum = sum + row[i];
                    // Add the new sum into our temporary heap
                    nextPq.add(newSum);
                    // If the heap size exceeds k, remove the largest element to keep only the k smallest sums
                    if (nextPq.size() > k) {
                        nextPq.poll();
                    }
                }
            }
            // Update our main priority queue with the newly computed k smallest sums for the next iteration
            pq = nextPq;
        }
        // Return the top of the max-heap, which represents the k-th smallest sum
        return pq.poll();
    }
}
```

## Interview Tips
- Start by explaining the naive brute force approach (generating all $N^M$ sums) and immediately point out why it is inefficient.
- Clearly articulate why a max-heap of size $K$ is the optimal choice for tracking the $K$ smallest elements.
- Mention the optimization of capping the column traversal at $\min(n, k)$ to show strong attention to performance details.

## Revision Checklist
- [ ] Understand why a max-heap is used to find the $K$-th smallest element.
- [ ] Explain the row-by-row accumulation logic.
- [ ] Justify the $\min(n, k)$ column optimization.
- [ ] Trace space and time complexities accurately.

## Similar Problems
- Find K Pairs with Smallest Sums
- Kth Smallest Element in a Sorted Matrix
- Kth Smallest Product of Two Sorted Arrays

## Tags
`Array` `Heap (Priority Queue)` `Matrix` `Binary Search`
