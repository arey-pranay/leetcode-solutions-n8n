# Kth Distinct String In An Array

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Array` `Hash Table` `String` `Counting`  
**Time:** O(N)  
**Space:** O(N)

---

## Solution (java)

```java
class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashSet<String> hs = new LinkedHashSet<>();
        HashSet<String> rem = new HashSet<>();
        for(String s : arr){
            if(!rem.contains(s) && !hs.contains(s)) hs.add(s);
            else if(hs.contains(s)){hs.remove(s); rem.add(s);}
        }
        for(String s : hs) if(--k==0) return s;
        return "";
    }
}
```

---

---
## Quick Revision
Finds the $k$-th string in an array that appears exactly once.
Uses a LinkedHashSet and a HashSet to track duplicates and maintain the original insertion order of unique strings.

## Intuition
The "aha moment" comes from realizing we need both fast lookup (to identify duplicates) and preservation of order (to find the $k$-th distinct element). By using a `LinkedHashSet` to track currently unique elements and a separate `HashSet` to permanently ban strings that appear more than once, we can filter duplicates in a single pass while retaining the relative order of the remaining unique elements.

## Algorithm
1. Initialize an empty `LinkedHashSet` named `hs` to store elements that have appeared uniquely so far, preserving their order.
2. Initialize an empty `HashSet` named `rem` to store strings that have appeared more than once and are permanently disqualified.
3. Iterate through each string `s` in the input array `arr`.
4. If `s` is in neither `hs` nor `rem`, it is the first time we see it, so add it to `hs`.
5. If `s` is already in `hs`, it means it's a duplicate. Remove it from `hs` and add it to `rem` so we never consider it distinct again.
6. After processing all elements, iterate through the remaining elements in `hs`.
7. Decrement $k$ for each element encountered, and return the element when $k$ reaches zero.
8. If the loop finishes and $k$ has not reached zero, return an empty string `""`.

## Concept to Remember
- Order preservation using `LinkedHashSet` when sequence matters alongside uniqueness.
- Trade-offs between multiple data structures vs. multi-pass frequency counting.
- Early filtering strategies to optimize space and time during linear scans.

## Common Mistakes
- Forgetting that duplicates can appear more than twice and failing to keep them out of the result.
- Misunderstanding $k$ as a 0-indexed position instead of a 1-indexed count.
- Using a standard `HashSet` which does not guarantee iteration order, leading to incorrect $k$-th selection.
- Modifying collections during iteration without using proper iterator removal methods (handled safely here via separate pass).

## Complexity Analysis
- Time: $O(N)$ - We iterate through the array of size $N$ once for insertion, and at most once through the distinct elements, with all set operations running in $O(1)$ average time.
- Space: $O(N)$ - In the worst-case scenario where all elements are unique, both sets will store up to $N$ elements.

## Commented Code
```java
class Solution {
    public String kthDistinct(String[] arr, int k) {
        // LinkedHashSet to store distinct strings while preserving their original insertion order
        LinkedHashSet<String> hs = new LinkedHashSet<>();
        // HashSet to keep track of strings that have duplicates and are permanently removed
        HashSet<String> rem = new HashSet<>();
        // Loop through each string in the input array
        for(String s : arr){
            // If the string is not yet in 'rem' and not yet in 'hs', it's the first occurrence
            if(!rem.contains(s) && !hs.contains(s)) hs.add(s);
            // If it is already in 'hs', it's a duplicate; remove from 'hs' and mark in 'rem'
            else if(hs.contains(s)){hs.remove(s); rem.add(s);}
        }
        // Iterate through the ordered unique strings to find the k-th distinct one
        for(String s : hs) if(--k==0) return s;
        // Return an empty string if there are fewer than k distinct strings
        return "";
    }
}
```

## Interview Tips
- Clarify whether $k$ is 1-indexed or 0-indexed (it is 1-indexed here, as seen by `--k == 0`).
- Discuss alternative approaches, such as a two-pass solution using a standard frequency map (`HashMap`), and explain why the `LinkedHashSet` approach is cleaner or more efficient.
- Mention time and space trade-offs clearly when using multiple collections.

## Revision Checklist
- [ ] Understand why `LinkedHashSet` is used instead of a standard `HashSet`.
- [ ] Trace the algorithm with an array containing duplicates.
- [ ] Explain the role of the `rem` set.
- [ ] Verify handling of edge cases where $k$ is greater than the number of distinct elements.

## Similar Problems
- First Unique Character in a String
- Top K Frequent Elements
- Majority Element

## Tags
`Array` `Hash Table` `String` `Counting`
