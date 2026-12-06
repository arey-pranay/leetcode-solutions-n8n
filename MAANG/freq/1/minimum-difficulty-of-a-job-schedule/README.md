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
Given an array of job difficulties and `d` days, find the minimum difficulty to schedule all jobs sequentially across `d` days.
Solve this using top-down dynamic programming with memoization by trying all valid partitions of jobs for the current day.

## Intuition
The core "aha moment" is realizing that because jobs must be completed in the exact given order and cannot be skipped, this problem boils down to placing partition boundaries between the jobs. We need to split the array of jobs into `d` contiguous non-empty sub-arrays such that the sum of the maximums of each sub-array is minimized. For any given day, we can choose to take a chunk of jobs starting from our current index, track the maximum difficulty in that chunk, and recursively compute the minimum difficulty for the remaining jobs over the remaining days.

## Algorithm
1. Check if the total number of jobs `n` is less than `d`. If so, it's impossible to assign at least one job per day, so return `-1`.
2. Initialize a 2D memoization table `memo` of size `n` by `d + 1` filled with `-1`.
3. Define a recursive helper function `func(index, days)` representing the minimum difficulty starting from `index` with `days` remaining.
4. Base case: If `days == 1`, we must do all remaining jobs from `index` to `n-1` on this single day. Find and return the maximum job difficulty in this remaining range.
5. Recursive case: Iterate through all possible ending points `i` for the current day, starting from `index` up to `n - days` (leaving enough jobs for the remaining days).
6. Maintain the running maximum job difficulty (`maxNum`) for the current day's chunk.
7. Recursively calculate the cost of the remaining days via `func(i + 1, days - 1)` and find the minimum possible sum of `maxNum + rem`.
8. Memoize the result for `(index, days)` and return it.

## Concept to Remember
- Dynamic Programming with State Transitions (Interval/Partition DP).
- Memoization to avoid overlapping subproblems.
- Bounding loop iterations to ensure valid state spaces (leaving enough elements for future days).

## Common Mistakes
- Forgetting to check if `n < d` upfront, which leads to out-of-bounds errors or invalid states.
- Incorrectly bounding the partition loop, causing the remaining days to starve for jobs.
- Failing to reset or initialize the memoization table properly with `-1`.
- Not handling the base case where `days == 1` correctly by missing the maximum difficulty calculation of the tail elements.

## Complexity Analysis
- Time: $O(n^2 \cdot d)$ - There are $n \cdot d$ states, and each state iterates up to $n$ times to find the optimal partition point.
- Space: $O(n \cdot d)$ - Required for the memoization table and the recursion stack depth of up to $d$.

## Commented Code
```java
class Solution {
    int[] arr; // Stores the difficulty of each job
    int n; // Total number of jobs
    int[][] memo; // Memoization table to store results of subproblems (index, days)
    
    public int minDifficulty(int[] jobDif, int d) {
        n = jobDif.length; // Get the total number of jobs
        if(n < d) return -1; // If there are fewer jobs than days, it's impossible
        arr = jobDif; // Assign job difficulties to class variable
        memo = new int[n][d+1]; // Initialize memo table for n indices and d+1 days
        for(int[] temp : memo) Arrays.fill(temp,-1); // Fill memo table with -1 indicating uncomputed states
        
        return func(0, d); // Start recursion from index 0 with d days remaining
    }
    
    private int func(int index, int days){ // Helper function: current job index and remaining days
        if(memo[index][days] != -1) return memo[index][days]; // Return cached result if already computed
        
        if(days == 1){ // Base case: if only 1 day is left, all remaining jobs must be done today
            int maxNum = 0; // Track the maximum difficulty for the last day
            for(int i = index; i < n; i++) maxNum = Math.max(maxNum, arr[i]); // Find max in remaining jobs
            return memo[index][days] = maxNum; // Memoize and return the max difficulty
        }
        
        int ans = Integer.MAX_VALUE; // Initialize answer with maximum possible value
        int maxNum = 0; // Track max difficulty for the current day's job slice
        
        // Loop through possible ending points for today's jobs, leaving at least (days - 1) jobs for future days
        for(int i = index; i <= n - days; i++){ 
            maxNum = Math.max(maxNum, arr[i]); // Update max difficulty for current day's slice
            int rem = func(i + 1, days - 1); // Recursively get min difficulty for remaining days
            ans = Math.min(ans, maxNum + rem); // Minimize the total difficulty
        }
        
        return memo[index][days] = ans; // Memoize the optimal result for this state and return
    }
}
```

## Interview Tips
- Clarify constraints early: Mention that jobs must be done in order and no day can be left empty.
- Start by explaining the brute force recursive approach (exploring all split points), then optimize it with memoization.
- Discuss how the loop bound `n - days` prevents invalid subproblems where later days run out of jobs.
- Be ready to convert the top-down solution to a bottom-up iterative DP approach if requested by the interviewer.

## Revision Checklist
- [ ] Understand why greedy approaches fail for this problem.
- [ ] Write down the state definition `func(index, days)`.
- [ ] Correctly identify the loop boundaries for partition choices.
- [ ] Handle the base case for `days == 1`.
- [ ] Analyze time and space complexity ($O(n^2 \cdot d)$).

## Similar Problems
- `Burst Balloons`
- `Split Array Largest Sum`
- `Painting Houses`
- `Decode Ways`

## Tags
`Array` `Dynamic Programming` `Memoization`
