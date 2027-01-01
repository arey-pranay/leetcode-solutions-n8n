# First Bad Version

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Array`  
**Time:** O(log n)  
**Space:** O(log n)

---

## Solution (java)

```java
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        return func(1,n);
    }
    public int func(int s, int e){
        int mid = s + (e-s)/2; 
        if(s==e) return s;
        if(isBadVersion(mid)) return func(s,mid);
        return func(mid+1, e);
    }
}
```

---

---
## Quick Revision
Finds the very first unstable release of software by minimizing API calls to check version validity.
Solved efficiently using binary search over the monotonic sequence of versions.

## Intuition
The "aha moment" in this problem is recognizing that the version history is a sorted boolean array of `false` (good) followed by `true` (bad). Because the property is monotonic—once a version is bad, all subsequent versions are also bad—we do not need to check every version linearly. Instead, we can apply binary search to locate the exact transition point where `isBadVersion` flips from `false` to `true`.

## Algorithm
1. Initialize the search range with two pointers: `left` set to 1 and `right` set to `n`.
2. Loop while `left` is less than `right` to continue narrowing down the search space.
3. Calculate the middle index using `mid = left + (right - left) / 2` to prevent potential integer overflow.
4. Call `isBadVersion(mid)` to check if the current middle version is bad.
5. If `isBadVersion(mid)` returns `true`, the first bad version is at `mid` or to its left; update `right = mid`.
6. If it returns `false`, the first bad version must be to the right; update `left = mid + 1`.
7. When the loop terminates (`left == right`), return `left` as the first bad version.

## Concept to Remember
- Binary Search on Answer space.
- Handling integer overflow when computing the midpoint (`left + (right - left) / 2`).
- Monotonicity as a prerequisite for binary search.
- Minimizing costly external API or I/O calls through logarithmic search bounds.

## Common Mistakes
- Using `mid = (left + right) / 2`, which can cause integer overflow in languages with fixed-width integers if the sum exceeds the maximum limit.
- Using an incorrect termination condition in the binary search loop, leading to infinite loops or off-by-one errors.
- Confusing boundaries when updating pointers, such as setting `right = mid - 1` instead of `right = mid` when `mid` itself could be the correct answer.
- Failing to account for constraints where `n = 1`.

## Complexity Analysis
- Time: O(log n) - The search space is halved with each iteration, requiring logarithmic time relative to the number of versions `n`.
- Space: O(1) - Iterative binary search uses a constant amount of extra memory regardless of the input
