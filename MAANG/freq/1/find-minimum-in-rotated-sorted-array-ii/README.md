# Find Minimum In Rotated Sorted Array Ii

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Binary Search`  
**Time:** O(n)  
**Space:** O(1)

---

## Solution (java)

```java
class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int s = 0;
        int e = n-1;
        while(s<e){
            int m = s + (e-s)/2;
            if(nums[s] < nums[m] && nums[m] < nums[e]) return nums[s];
            else if(nums[e] < nums[m]) s = m+1; // right me kahi messup hua, right hi jaana
            else if(nums[s] < nums[m]) e = m;   // left me kahi smaller hai, left hi jaana
            else e--; //mid is smaller than both ends. 
        }
        return nums[s];
    }
}

// [4, 5, 6, 7, 0, 1, 2] 
// s               m  e


```

---

---
## Quick Revision
Finds the minimum element in a rotated sorted array that may contain duplicate values using modified binary search.
Achieves $O(n)$ worst-case time by linearly shrinking the search space when duplicates make order determination ambiguous.

## Intuition
The "aha moment" in standard binary search on rotated arrays is comparing the middle element with the endpoints to determine which half is strictly sorted. However, duplicates introduce ambiguity: if `nums[s] == nums[m]` and `nums[m] == nums[e]`, we cannot definitively tell whether the minimum lies in the left or right half. To resolve this, when duplicates block our normal logic, we safely decrement the right pointer (`e--`), bypassing the duplicate element and preventing infinite loops while ensuring the true minimum is never skipped.

## Algorithm
1. Initialize two pointers: `s` at the start (`0`) and `e` at the end (`nums.length - 1`).
2. Run a while loop as long as `s < e`.
3. Calculate the middle index `m = s + (e - s) / 2`.
4. If `nums[s] < nums[m]` and `nums[m] < nums[e]`, the current range is strictly sorted; return `nums[s]`.
5. If `nums[e] < nums[m]`, the minimum lies in the right half; update `s = m + 1`.
6. If `nums[s] < nums[m]`, the minimum lies in the left half or includes `m`; update `e = m`.
7. If elements at `s`, `m`, and `e` are equal (or standard rules fail due to duplicates), decrement `e` by 1 (`e--`) to eliminate the duplicate and narrow the search space.
8. When the loop terminates (`s == e`), return `nums[s]` as the minimum element.

## Concept to Remember
- Modified Binary Search for handling non-strictly increasing numeric sequences.
- Dealing with duplicates in logarithmic-style search spaces which degrade performance to linear time in the worst case.
- Invariant preservation: keeping the minimum element always within the search range `[s, e]`.

## Common Mistakes
- Forgetting to handle duplicate elements, leading to infinite loops or incorrect comparisons.
- Assuming that binary search on rotated sorted arrays with duplicates can always achieve strict $O(\log n)$ performance.
- Using `s = m` instead of `s = m + 1` or `e = m` incorrectly, causing potential off-by-one errors or missed elements.
- Returning the index instead of the value, or vice versa.

## Complexity Analysis
- Time: $O(n)$ - In the worst-case scenario where all elements are identical (e.g., `[2, 2, 2, 2, 2]`), the algorithm decrements the end pointer one by one, scanning the entire array.
- Space: $O(1)$ - Only a constant amount of extra space for pointers (`s`, `e`, `m`) is used.

## Commented Code
```java
class Solution {
    public int findMin(int[] nums) {
        // Get the total number of elements in the array
        int n = nums.length;
        // Initialize the start pointer at the beginning of the array
        int s = 0;
        // Initialize the end pointer at the end of the array
        int e = n - 1;
        
        // Loop until the search space is reduced to a single element
        while (s < e) {
            // Calculate the middle index safely to prevent integer overflow
            int m = s + (e - s) / 2;
            
            // If the subarray from s to e is strictly sorted, s is the minimum
            if (nums[s] < nums[m] && nums[m] < nums[e]) return nums[s];
            // If the right half is unsorted, the minimum must be in the right half
            else if (nums[e] < nums[m]) s = m + 1; 
            // If the left half is strictly sorted, the minimum is in the left half or at m
            else if (nums[s] < nums[m]) e = m;   
            // If duplicates obscure the order, safely decrement e to shrink the search space
            else e--; 
        }
        
        // When s meets e, point to the minimum element
        return nums[s];
    }
}
```

## Interview Tips
- Clarify whether duplicates are allowed in the input array right at the beginning.
- Explain the worst-case scenario clearly: emphasize why duplicates force $O(n)$ time complexity despite looking like a binary search problem.
- Walk through a duplicate-heavy test case (like `[1, 3, 3]` or `[3, 1, 3, 3]`) to demonstrate how `e--` resolves ambiguity.
- Mention the distinction between this problem and "Find Minimum in Rotated Sorted Array I" where all elements are unique.

## Revision Checklist
- [ ] Understand why standard binary search fails with duplicates.
- [ ] Memorize the role of the `e--` fallback condition.
- [ ] Trace the algorithm with an array containing multiple identical rotated elements.
- [ ] Be ready to discuss the time and space complexity trade-offs.

## Similar Problems
- Find Minimum in Rotated Sorted Array
- Search in Rotated Sorted Array
- Search in Rotated Sorted Array II

## Tags
`Array` `Binary Search`
