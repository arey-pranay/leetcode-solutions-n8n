# Find Minimum In Rotated Sorted Array Ii

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Binary Search`  
**Time:** O(N)  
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
Find the minimum element in a rotated sorted array that may contain duplicate values.
Solve this using a modified binary search where duplicates are handled by shrinking the right boundary (`e--`).

## Intuition
The "aha moment" in this problem is realizing that duplicates break the strict monotonicity needed for standard binary search. When `nums[s] == nums[m] == nums[e]`, we cannot reliably determine which half contains the inflection point (minimum element). By safely decrementing the end pointer (`e--`), we eliminate a duplicate without losing the true minimum, reducing the worst-case scenario gracefully.

## Algorithm
1. Initialize two pointers, `s = 0` and `e = nums.length - 1`.
2. Loop while `s < e` to continuously narrow down the search space.
3. Calculate the midpoint `m = s + (e - s) / 2`.
4. If `nums[s] < nums[m]` and `nums[m] < nums[e]`, the subsegment is fully sorted, so `nums[s]` is the minimum.
5. If `nums[e] < nums[m]`, the minimum lies in the right half, so update `s = m + 1`.
6. If `nums[s] < nums[m]`, the minimum lies in the left half or includes `m`, so update `e = m`.
7. If elements at `s`, `m`, and `e` are equal, we cannot decide which side to drop; decrement `e` by 1 (`e--`).
8. Return `nums[s]` once the loop terminates when `s == e`.

## Concept to Remember
- Modified Binary Search for handling non-unique elements.
- Logarithmic time complexity breakdown in the presence of duplicates ($O(N)$ worst-case).
- Maintaining search boundaries invariant properties during pivot detection.

## Common Mistakes
- Forgetting to handle duplicate elements, leading to incorrect assumptions about sorted halves.
- Falling into an infinite loop by shrinking pointers incorrectly when duplicates occur at boundaries.
- Using `s <= e` instead of `s < e`, which can cause out-of-bounds errors or infinite loops when pointers converge.
- Assuming the time complexity is strictly $O(\log N)$ in all cases (it degrades to $O(N)$ when all elements are duplicates).

## Complexity Analysis
- Time: $O(N)$ - In the worst-case scenario with many duplicates (e.g., `[1, 1, 1, 0, 1]`), the algorithm may degrade to linear time because of the `e--` step.
- Space: $O(1)$ - Only a constant amount of extra space is used for pointers.

## Commented Code
```java
class Solution {
    public int findMin(int[] nums) {
        // Get the length of the input array to set the right boundary.
        int n = nums.length;
        // Initialize the start pointer at the beginning of the array.
        int s = 0;
        // Initialize the end pointer at the last index of the array.
        int e = n - 1;
        // Loop until the search space is reduced to a single element.
        while (s < e) {
            // Calculate the middle index to prevent integer overflow.
            int m = s + (e - s) / 2;
            // If the current range is strictly increasing, the start is the minimum.
            if (nums[s] < nums[m] && nums[m] < nums[e]) return nums[s];
            // If the element at end is less than mid, the minimum is in the right half.
            else if (nums[e] < nums[m]) s = m + 1; 
            // If the element at start is less than mid, the minimum is in the left half.
            else if (nums[s] < nums[m]) e = m;   
            // If boundaries and mid are equal, decrement 'e' to bypass duplicates.
            else e--; 
        }
        // Return the element at the convergence point as the minimum.
        return nums[s];
    }
}
```

## Interview Tips
- Clarify with the interviewer whether the array contains duplicates upfront, as this distinguishes Part I from Part II.
- Discuss the worst-case time complexity ($O(N)$) openly, explaining why duplicates force a linear scan equivalent in degenerate cases.
- Walk through a duplicate-heavy test case to demonstrate how the `e--` condition prevents infinite loops.

## Revision Checklist
- [ ] Understand why duplicates break standard binary search logic.
- [ ] Memorize the exact condition for shrinking the right boundary (`e--`).
- [ ] Trace through an array with all identical elements.
- [ ] Explain time and space complexity differences from Part I.

## Similar Problems
- Find Minimum in Rotated Sorted Array
- Search in Rotated Sorted Array
- Search in Rotated Sorted Array II

## Tags
`Array` `Binary Search`
