# Range Sum Query Mutable

**Difficulty:** Medium  
**Language:** Java  
**Tags:** `Array` `Divide and Conquer` `Design` `Binary Indexed Tree` `Segment Tree` `Sqrt Decomposition`  
**Time:** O(N)  
**Space:** O(N)

---

## Solution (java)

```java
class NumArray {
    int n;
    int[] seg;
    int[] nums;
    int low;
    int high;
    public NumArray(int[] nums) {
        n = nums.length;
        this.nums = nums;
        seg = new int[4*n];
        build(0,0,n-1);
    }
    private void build(int i, int low, int high){
        if(low==high){
            seg[i] = nums[low];
            return;
        }
        int mid = low + (high-low)/2;
        int lc = 2*i + 1, rc = 2*i + 2;
        
        build(lc,low,mid);
        build(rc,mid+1,high);
        seg[i] = seg[lc] + seg[rc]; // kyonki ye dono uske child values hai 
    }
    private void uH(int index, int val, int low, int high,  int i){
        if(low == high){ // ensure that it is a leaf node, and since we were following the correct path, we reached correct leaf node
            seg[i] = val;
            return;
        }
        int mid = low + (high-low)/2;
        int lc = 2*i + 1, rc = 2*i + 2;
        if(index <= mid) uH(index, val, low, mid, lc);
        else  uH(index, val, mid+1, high, rc);
        seg[i]  = seg[lc] + seg[rc];
        return ;
    }
    public void update(int index, int val) {
        uH(index,val,0,n-1,0); //updateHelper
    }
    private int sRH(int left, int right , int low , int high, int i){
        // invalid case
        if(high<left || low>right) return 0; //segment exists outside the needed bundary
        if(left<=low && right>=high) return seg[i];
        int lc = 2*i + 1, rc = 2*i + 2;
        int mid = low + (high-low)/2;
        return sRH(left,right,low,mid,lc) + sRH(left,right,mid+1,high,rc);
    }
    public int sumRange(int left, int right) {
        return sRH(left,right,0,n-1,0); // sumRangeHelper
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */
```

---

---
## Quick Revision
Given an array that undergoes frequent point updates and range sum queries, efficiently perform both operations.
Solve this by utilizing a Segment Tree to handle updates and queries in logarithmic time.

## Intuition
When an array undergoes frequent modifications and range sum queries, a naive array traversal takes $O(N)$ per operation, while a prefix sum array takes $O(N)$ to update. The "aha moment" is realizing that a Segment Tree partitions the array into segments hierarchically. Each node stores the sum of a specific range. When a single element changes, only the nodes on the path from the root to that leaf need to be updated ($O(\log N)$). Similarly, any range query can be broken down into a combination of pre-computed tree node segments, also taking $O(\log N)$ time.

## Algorithm
1. Initialize the Segment Tree array `seg` of size $4N$ and store a reference to the input `nums` array.
2. **Build Phase:** Recursively divide the array range `[low, high]` into halves. Calculate the left child index as `2*i + 1` and the right child index as `2*i + 2`.
3. Stop recursion when `low == high` (leaf node), and assign `seg[i] = nums[low]`.
4. After building children, compute the current node's value as the sum of its children: `seg[i] = seg[lc] + seg[rc]`.
5. **Update Phase (`uH`):** Traverse down the tree to the leaf corresponding to the target `index`. Update the leaf value, and on the way back up, recalculate the parent segment sums.
6. **Query Phase (`sRH`):** Traverse the tree using three conditions: complete overlap (return node value), no overlap (return 0), and partial overlap (recurse into both children and sum their results).

## Concept to Remember
- **Hierarchical Decomposition:** Breaking down a linear structure into a binary tree structure to balance update and query costs.
- **Tree Representation in Arrays:** Representing a complete binary tree efficiently using a 1D array where a node at index `i` has children at `2*i + 1` and `2*i + 2`.
- **Segment Tree Range Overlaps:** The three fundamental range cases in tree queries: total disjoint, complete containment, and partial overlap.

## Common Mistakes
- Allocating the segment tree array with a size less than $4N$, which can cause `ArrayIndexOutOfBoundsException` for non-power-of-two array lengths.
- Confusing 0-based and 1-based indexing formulas for tree children calculation.
- Incorrectly handling range conditions in `sumRange` (e.g., swapping or misinterpreting the boundaries of `high < left || low > right`).
- Forgetting to update the parent nodes' values on the recursion stack unwinding phase during point updates.

## Complexity Analysis
- Time: O(N) to build the tree initially, and O(\log N) for each update and sumRange query because the height of the segment tree is \log N.
- Space: O(N) to store the segment tree array of size $4N$ and maintain recursive call stack frames of depth $\log N$.

## Commented Code
```java
class NumArray {
    int n;             // Stores the length of the input array
    int[] seg;         // Array representing the Segment Tree
    int[] nums;        // Reference to the original input array
    int low;           // Lower bound tracker (class scope, though overridden locally)
    int high;          // Upper bound tracker (class scope, though overridden locally)

    public NumArray(int[] nums) {
        n = nums.length;                 // Initialize array length
        this.nums = nums;                // Store input array reference
        seg = new int[4 * n];            // Allocate 4*N space for the segment tree to prevent overflow
        build(0, 0, n - 1);              // Build the segment tree starting from root index 0 for range [0, n-1]
    }

    private void build(int i, int low, int high) {
        if (low == high) {               // Base case: when we reach a leaf node
            seg[i] = nums[low];          // Assign the original array value to the leaf node
            return;                      // Exit recursion
        }
        int mid = low + (high - low) / 2; // Find the midpoint to divide the range
        int lc = 2 * i + 1, rc = 2 * i + 2; // Calculate left child (lc) and right child (rc) indices
        
        build(lc, low, mid);             // Recursively build the left subtree
        build(rc, mid + 1, high);        // Recursively build the right subtree
        seg[i] = seg[lc] + seg[rc];      // Combine child segment sums into the current parent node
    }

    private void uH(int index, int val, int low, int high, int i) {
        if (low == high) {               // Base case: reached the exact leaf node for the target index
            seg[i] = val;                // Update the leaf node with the new value
            return;                      // Exit recursion
        }
        int mid = low + (high - low) / 2; // Find the midpoint of the current segment
        int lc = 2 * i + 1, rc = 2 * i + 2; // Calculate left and right child indices
        if (index <= mid)                // If the target index lies in the left half
            uH(index, val, low, mid, lc); // Recurse down the left child
        else                             // Otherwise, it lies in the right half
            uH(index, val, mid + 1, high, rc); // Recurse down the right child
        seg[i] = seg[lc] + seg[rc];      // Update the current node's sum on the way back up the call stack
        return;                          
    }

    public void update(int index, int val) {
        uH(index, val, 0, n - 1, 0);     // Initiate point update helper starting from the root
    }

    private int sRH(int left, int right, int low, int high, int i) {
        if (high < left || low > right)  // Condition 1: No overlap between query range and segment range
            return 0;                    // Return 0 as it contributes nothing to the sum
        if (left <= low && right >= high) // Condition 2: Total overlap (segment is completely inside query range)
            return seg[i];               // Return the pre-calculated sum of this segment node
        int lc = 2 * i + 1, rc = 2 * i + 2; // Condition 3: Partial overlap, calculate children indices
        int mid = low + (high - low) / 2; // Find midpoint
        return sRH(left, right, low, mid, lc) + sRH(left, right, mid + 1, high, rc); // Sum results from both subtrees
    }

    public int sumRange(int left, int right) {
        return sRH(left, right, 0, n - 1, 0); // Initiate range sum query helper starting from the root
    }
}
```

## Interview Tips
- Mention alternative data structures like Binary Indexed Trees (Fenwick Trees) as they provide similar $O(\log N)$ time complexities with simpler code and less memory overhead.
- Clarify whether the problem allows range updates (which would necessitate Lazy Propagation) or strictly point updates.
- Walk the interviewer through the array size formula ($4N$) to demonstrate deep understanding of complete binary tree sizing.
- Discuss trade-offs: Segment trees use more memory and have higher implementation complexity than arrays, but excel when mixed read/write operations occur.

## Revision Checklist
- [ ] Understand why $4N$ size is allocated for the segment tree.
- [ ] Be able to write the tree building recursion from scratch.
- [ ] Explain the three cases of range overlap in `sumRange`.
- [ ] Trace how point update propagates changes up to the root.
- [ ] Know the time and space complexities by heart.

## Similar Problems
- Range Sum Query - Immutable
- Range Sum Query 2D - Mutable
- Count of Smaller Numbers After Self
- Reverse Pairs

## Tags
`Array` `Design` `Tree` `Segment Tree`
