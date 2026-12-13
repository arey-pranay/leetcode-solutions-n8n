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
Given an array that undergoes frequent point updates and range sum queries, efficiently manage both operations.
Solve it using a Segment Tree data structure to achieve logarithmic time complexity for both updates and range queries.

## Intuition
The "aha moment" is realizing that while prefix sums allow $O(1)$ range queries, updates take $O(N)$ time, and while raw arrays allow $O(1)$ updates, range sums take $O(N)$ time. A Segment Tree bridges this gap by organizing the array hierarchically as a binary tree, where each node stores the sum of a specific range, allowing both updates and queries to traverse down the tree in $O(\log N)$ time.

## Algorithm
1. Initialize the Segment Tree array `seg` with a size of $4 \times N$ to safely accommodate all nodes of the complete binary tree representation.
2. Build the tree recursively: if `low == high`, set the leaf node `seg[i] = nums[low]`; otherwise, divide the range at `mid`, recursively build left and right children, and set `seg[i] = seg[lc] + seg[rc]`.
3. To update an element at a given index, traverse down the tree recursively by comparing the target index with the `mid` of the current range until reaching the matching leaf node.
4. Update the leaf node value, and on the way back up the recursion stack, recompute and update parent segment values.
5. To query a range `[left, right]`, traverse the tree while handling three range overlap conditions: complete overlap (return segment value), no overlap (return 0), and partial overlap (recurse into both children and sum their results).

## Concept to Remember
- Segment Trees: A binary tree used for storing intervals or segments, enabling fast interval queries and updates.
- Tree Representation in Arrays: Storing a binary tree in a flat array where for a node at index `i`, its left child is at `2*i + 1` and its right child is at `2*i + 2`.
- Divide and Conquer: Breaking down range queries and updates into smaller sub-problems over binary partitions.

## Common Mistakes
- Allocating insufficient memory for the segment tree array (must be at least $4N$ to prevent `ArrayIndexOutOfBoundsException`).
- Incorrectly handling base cases in the range query helper, resulting in missing intervals or returning values outside the query bounds.
- Forgetting to update parent segment node values during the recursion unwind phase of the update operation.
- Confusing array indices with segment tree node indices.

## Complexity Analysis
- Time: O(N) to build the tree initially, and O(\log N) for each update and sumRange query because the height of the segment tree is balanced at \log_2 N.
- Space: O(N) to store the segment tree array of size 4N and maintain recursion stack frames up to a depth of O(\log N).

## Commented Code
```java
class NumArray {
    int n;           // Stores the total number of elements in the original array
    int[] seg;       // Array representing the Segment Tree structure
    int[] nums;      // Reference to the original input array
    int low;         // Unused class-level field placeholder for lower bounds
    int high;        // Unused class-level field placeholder for upper bounds
    
    public NumArray(int[] nums) {
        n = nums.length;                 // Initialize array size
        this.nums = nums;                // Store the reference to original array
        seg = new int[4 * n];            // Allocate 4*n space for segment tree to ensure safety
        build(0, 0, n - 1);              // Kick off tree construction from root index 0 for range [0, n-1]
    }
    
    private void build(int i, int low, int high) {
        if (low == high) {               // Base case: when low equals high, we are at a leaf node
            seg[i] = nums[low];          // Assign the original array value to the leaf node
            return;                      // Exit the recursion
        }
        int mid = low + (high - low) / 2;// Find the middle index to split the range
        int lc = 2 * i + 1, rc = 2 * i + 2; // Calculate indices for left and right children
        
        build(lc, low, mid);             // Recursively build the left subtree
        build(rc, mid + 1, high);        // Recursively build the right subtree
        seg[i] = seg[lc] + seg[rc];      // Combine children sums to compute the current parent segment sum
    }
    
    private void uH(int index, int val, int low, int high, int i) {
        if (low == high) {               // Base case: reached the exact leaf node corresponding to the target index
            seg[i] = val;                // Update the segment tree leaf node with the new value
            return;                      // Exit the recursion
        }
        int mid = low + (high - low) / 2;// Find the middle index of the current range
        int lc = 2 * i + 1, rc = 2 * i + 2; // Calculate left and right child indices
        if (index <= mid)                // If target index lies in the left half
            uH(index, val, low, mid, lc); // Recurse down the left child
        else                             // Otherwise, target index lies in the right half
            uH(index, val, mid + 1, high, rc); // Recurse down the right child
        seg[i] = seg[lc] + seg[rc];      // Update parent segment sum on the way back up
        return;                          // Return from recursion frame
    }
    
    public void update(int index, int val) {
        uH(index, val, 0, n - 1, 0);     // Public wrapper calling the update helper starting from root
    }
    
    private int sRH(int left, int right, int low, int high, int i) {
        if (high < left || low > right)  // No Overlap condition: segment range falls completely outside query range
            return 0;                    // Return 0 as it contributes nothing to the sum
        if (left <= low && right >= high)// Complete Overlap condition: segment range is completely inside query range
            return seg[i];               // Return the precomputed sum of this segment
        int lc = 2 * i + 1, rc = 2 * i + 2; // Partial overlap: calculate child indices
        int mid = low + (high - low) / 2;// Find middle index
        return sRH(left, right, low, mid, lc) + sRH(left, right, mid + 1, high, rc); // Sum results from both children
    }
    
    public int sumRange(int left, int right) {
        return sRH(left, right, 0, n - 1, 0); // Public wrapper calling the range sum helper starting from root
    }
}
```

## Interview Tips
- Clarify whether updates or queries are more frequent; if queries vastly outnumber updates, a static prefix sum array is better ($O(1)$ query, $O(N)$ update).
- Mention alternative data structures like Fenwick Trees (Binary Indexed Trees) which achieve the same time complexities with simpler code and less memory overhead.
- Walk through a small example (e.g., array of size 4) to trace how tree indices and range overlaps are evaluated.
- Discuss edge cases such as array size of 1, or query ranges covering the entire array.

## Revision Checklist
- [ ] Understand why $4N$ space is required for the segment tree array.
- [ ] Be able to write the `build` function from scratch without referencing notes.
- [ ] Master the three overlap conditions for range queries (no, complete, partial).
- [ ] Explain why updates take $O(\log N)$ time.
- [ ] Know when to use a Segment Tree vs. a Fenwick Tree vs. Prefix Sums.

## Similar Problems
- Range Sum Query - Immutable
- Range Sum Query 2D - Mutable
- Count of Smaller Numbers After Self
- Queue Reconstruction by Height

## Tags
`Array` `Design` `Segment Tree` `Binary Indexed Tree`
