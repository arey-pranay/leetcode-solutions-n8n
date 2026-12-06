# Minimum Difficulty Of A Job Schedule

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Dynamic Programming`  
**Time:** O(n^2 \cdot d)  
**Space:** O(n \cdot d)

---

## Solution (java)

```java
class Solution {
    int[] arr;
    int n;
    int[][] memo;
    public int minDifficulty(int[] jobDif, int d) {
        n = jobDif.length;
        if(n < d) return -1;
        arr = jobDif;
        memo = new int[n][d+1];
        for(int[] temp : memo) Arrays.fill(temp,-1);
        
        // // jobs cant be skipped, l to r        
        // agr max boundary pe nhi hai, then max + both boundaries ke d-1 numbers ka combination
        return func(0,d);
    }
    
    private int func(int index, int days){ // hum kis index pr khade hai aur hume kitne aur days cover krne hai
        if(memo[index][days]!=-1) return memo[index][days];
        if(days==1){
            int maxNum = 0;
            for(int i=index;i<n;i++)maxNum = Math.max(maxNum, arr[i]);
            return memo[index][days] = maxNum;
        }
        int ans = Integer.MAX_VALUE;
        int maxNum =  0;
        for(int i=index; i<=n-days; i++){ // last me days no. of tasks bachne chahiye, because we need to use all D days.
            maxNum = Math.max(maxNum, arr[i]);
            int rem = func(i+1, days-1);
            ans = Math.min(ans, maxNum+rem);
        }
        return memo[index][days] = ans;
    }
}

```

---

---
## Quick Revision
Find the minimum difficulty to schedule a given list of jobs over $d$ days without changing their order and doing at least one job per day.
Solve it using Top-Down Dynamic Programming (Memoization) by trying all valid cut points for the current day and taking the minimum of the maximum job difficulty on each day.

## Intuition
The "aha moment" occurs when we realize that since job order must be preserved and every day must have at least one job, we are partitioning the array into $d$ contiguous subarrays. For a given starting index and remaining days, we can iterate through all possible ending points for the current day. As we expand the current day's job list one by one, we track the maximum difficulty seen so far. We then recursively calculate the minimum difficulty for the remaining jobs in the remaining days and add it to our current maximum. Memorizing the state `(index, days)` avoids redundant subproblem calculations.

## Algorithm
1. Check if the total number of jobs $n$ is less than $d$. If so, it's impossible to schedule at least one job per day, so return `-1`.
2. Initialize a 2D memoization table `memo` of size $n \times (d + 1)$ with `-1` to store results of subproblems.
3. Define a recursive helper function `func(index, days)` which computes the minimum difficulty starting from `index` with `days` remaining.
4. Base Case: If `days == 1`, we must do all remaining jobs from `index` to $n-1$ today. Find and return the maximum difficulty in this range.
5. Recursive Step: Iterate through all possible cut points $i$ from `index` up to $n - \text{days}$ (leaving enough elements for the remaining days).
6. Maintain the maximum job difficulty (`maxNum`) from `index` up to $i$.
7. Recursively compute the cost of the rest of the schedule: `func(i + 1, days - 1)`.
8. Update our answer with the minimum of `maxNum + remaining_cost` across all valid cut points $i$.
9. Store the computed result in `memo[index][days]` and return it.

## Concept to Remember
- Dynamic Programming on Subarrays / Partition DP problems.
- State definition in recursion: `(current_index, remaining_days)`.
- Bounding the loop variable to ensure enough elements remain for future days (`n - days`).

## Common Mistakes
- Forgetting the edge case where $n < d$, which should immediately return `-1`.
- Incorrect loop boundaries for partitioning, leading to running out of jobs for the remaining days.
- Not preserving or resetting the running maximum correctly for each new potential partition point.
- Failing to use memoization, resulting in an exponential time complexity explosion.

## Complexity Analysis
- Time: $O(n^2 \cdot d)$ - There are $O(n \cdot d)$ states. For each state, we iterate up to $n$ times to find the optimal cut point.
- Space: $O(n \cdot d)$ - The space is dominated by the 2D memoization table of size $n \times (d + 1)$ and the recursion stack depth of up to $O(d)$.

## Commented Code
```java
class Solution {
    int[] arr; // Array storing the difficulty of each job
    int n; // Total number of jobs
    int[][] memo; // Memoization table to store results of subproblems

    public int minDifficulty(int[] jobDif, int d) {
        n = jobDif.length;
        // If there are fewer jobs than days, it's impossible to do at least one job per day
        if(n < d) return -1;
        arr = jobDif;
        // Initialize memo table with -1 (uncomputed states)
        memo = new int[n][d+1];
        for(int[] temp : memo) Arrays.fill(temp, -1);
        
        // Start the recursion from index 0 with 'd' days remaining
        return func(0, d);
    }
    
    private int func(int index, int days) { 
        // Return already computed result if present in memo table
        if(memo[index][days] != -1) return memo[index][days];
        
        // Base case: if only 1 day is left, all remaining jobs must be done today
        if(days == 1) {
            int maxNum = 0;
            // Find the maximum difficulty among all remaining jobs
            for(int i = index; i < n; i++) {
                maxNum = Math.max(maxNum, arr[i]);
            }
            // Store in memo and return
            return memo[index][days] = maxNum;
        }
        
        int ans = Integer.MAX_VALUE;
        int maxNum = 0;
        
        // Iterate through possible ending points for the current day's jobs.
        // We leave enough elements (days - 1) for the remaining days.
        for(int i = index; i <= n - days; i++) {
            // Track the maximum difficulty of jobs assigned to the current day
            maxNum = Math.max(maxNum, arr[i]);
            // Recursively find the minimum difficulty for the remaining days
            int rem = func(i + 1, days - 1);
            // Combine current day's max with remaining days' min difficulty
            ans = Math.min(ans, maxNum + rem);
        }
        
        // Save the result in the memo table and return it
        return memo[index][days] = ans;
    }
}
```

## Interview Tips
- Clarify constraints early: Mention that job order cannot be changed, which signals a partition DP pattern rather than a greedy or sorting approach.
- Discuss space optimization: Mention that this top-down approach can also be implemented bottom-up, though top-down is often cleaner to write and debug during an interview.
- Walk through the base case and loop boundaries clearly to show you understand how to avoid out-of-bounds errors when splitting arrays.

## Revision Checklist
- [ ] Checked for edge cases where $n < d$
- [ ] Defined state variables clearly (`index`, `days`)
- [ ] Handled the base case (`days == 1`) correctly
- [ ] Bounded the partition loop using `n - days`
- [ ] Implemented memoization to prevent redundant calculations

## Similar Problems
- Burst Balloons
- Guess Number Higher or Lower II
- Split Array Largest Sum
- Tallest Billboard

## Tags
`Array` `Dynamic Programming` `Memoization`
