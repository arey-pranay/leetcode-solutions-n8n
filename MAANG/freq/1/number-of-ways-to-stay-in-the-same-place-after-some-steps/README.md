# Number Of Ways To Stay In The Same Place After Some Steps

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Dynamic Programming`  
**Time:** O(\text{steps} \times \min(\text{arrLen}, \text{steps})  
**Space:** O(\text{steps} \times \min(\text{arrLen}, \text{steps})

---

## Solution (java)

```java
class Solution {
    int MOD = (int)1e9 + 7;
    int[][] memo;
    public int numWays(int steps, int arrLen) {
        memo = new int[Math.min(arrLen,steps+1)][steps+1];
        for(int[] temp : memo) Arrays.fill(temp,-1);
        return func(0,0,steps,arrLen)%MOD;
    }

    
    private int func(int left, int right, int steps, int arrLen){
        int currPos = right-left;
        if(currPos<0 || currPos>=arrLen || currPos-steps > 0) return 0; //third check is: jahan hum khade hai, wahan se sb steps minus krdiye (mtlb left chle gye) to bhi agr 0 nhi pohch skte
        if(steps==0) return left==right ? 1 : 0;
        if(memo[currPos][steps]!=-1) return memo[currPos][steps];
        steps--;
        int ans = 0;
        ans = (ans + func(left+1,right,steps,arrLen)%MOD)%MOD; // < go left
        ans = (ans + func(left, right+1, steps, arrLen)%MOD)%MOD;// > go right
        ans = (ans + func(left,right,steps,arrLen)%MOD)%MOD; // . don't go anywhere
        return memo[currPos][steps+1]= ans; 
    }
}



```

---

---
## Quick Revision
Find the number of ways to make a sequence of `steps` moves (left, right, or stay) to end up at index 0 in an array of size `arrLen`.
Solved using dynamic programming with memoization, tracking the current position and remaining steps while leveraging bounds pruning.

## Intuition
The "aha moment" is realizing that you can never travel further than `steps` indices away from the start because you need at least as many steps to return to index 0. This bounds the search space effectively, meaning the maximum relevant array length is bounded by `min(arrLen, steps + 1)`. We can model the choices at each step as a recursive tree with three branches (move left, move right, stay) and optimize it using memoization based on the current position and remaining steps.

## Algorithm
1. Determine the maximum reachable position, which is `maxPos = Math.min(arrLen, steps + 1)`, to bound the memoization table size.
2. Initialize a 2D memoization array of size `maxPos × (steps + 1)` with `-1` to cache subproblem results.
3. Define a recursive helper function `func(left, right, steps, arrLen)` that computes valid paths.
4. Base case 1: Check boundaries and feasibility. If `currPos < 0`, `currPos >= arrLen`, or if remaining steps are insufficient to return to zero (`currPos > steps`), return `0`.
5. Base case 2: If `steps == 0`, return `1` if we are at the start (`left == right`), otherwise `0`.
6. Check if the subproblem `(currPos, steps)` is already computed in the memo table; if so, return the cached result.
7. Recurse by taking the three possible actions (decrement steps): move left, move right, or stay.
8. Accumulate the results of the three choices modulo $10^9 + 7$, store the result in the memo table, and return it.

## Concept to Remember
- State Reduction: Recognizing that `arrLen` can be excessively large, but we only ever need to visit indices up to `steps`.
- Memoization vs Tabulation: Optimizing top-down recursion to avoid redundant computations in overlapping subproblems.
- Modular Arithmetic: Handling large numbers by applying modulo operations at each addition step to prevent integer overflow.

## Common Mistakes
- Forgetting to bound the array length by `steps + 1`, which leads to memory limit exceeded (MLE) or out-of-bounds errors.
- Not pruning the search space when remaining steps are fewer than the distance to the origin (`currPos > steps`).
- Forgetting to apply modulo arithmetic at every addition step, resulting in arithmetic overflow.
- Incorrectly handling base cases when `steps == 0` by not verifying whether the current position is indeed the starting position.

## Complexity Analysis
- Time: $O(\text{steps} \times \min(\text{arrLen}, \text{steps}))$ - There are at most $\min(\text{arrLen}, \text{steps} + 1)$ possible positions and `steps` remaining states, each taking $O(1)$ transitions.
- Space: $O(\text{steps} \times \min(\text{arrLen}, \text{steps}))$ - Required to store the states in the 2D memoization table and the recursion stack.

## Commented Code
```java
class Solution {
    // Define the modulo constant required by the problem description
    int MOD = (int)1e9 + 7;
    // Declare a memoization table to cache results of subproblems
    int[][] memo;
    
    public int numWays(int steps, int arrLen) {
        // Initialize memo table. Max position we can reach is min(arrLen, steps + 1)
        memo = new int[Math.min(arrLen, steps + 1)][steps + 1];
        // Fill the memo table with -1 to indicate uncalculated states
        for(int[] temp : memo) Arrays.fill(temp, -1);
        // Start recursion from position 0 (left=0, right=0) with total steps
        return func(0, 0, steps, arrLen) % MOD;
    }
    
    private int func(int left, int right, int steps, int arrLen){
        // Calculate the current absolute position from left and right movements
        int currPos = right - left;
        // Pruning: if out of bounds on left/right, or if remaining steps cannot cover the distance back to 0
        if(currPos < 0 || currPos >= arrLen || currPos - steps > 0) return 0;
        // Base case: if no steps remain, check if we are successfully back at index 0 (left == right)
        if(steps == 0) return left == right ? 1 : 0;
        // Return cached result if this state has already been solved
        if(memo[currPos][steps] != -1) return memo[currPos][steps];
        
        // Decrement the available steps for the next recursive branches
        steps--;
        int ans = 0;
        // Choice 1: Move left (increment left pointer)
        ans = (ans + func(left + 1, right, steps, arrLen) % MOD) % MOD;
        // Choice 2: Move right (increment right pointer)
        ans = (ans + func(left, right + 1, steps, arrLen) % MOD) % MOD;
        // Choice 3: Stay in place (neither pointer changes)
        ans = (ans + func(left, right, steps, arrLen) % MOD) % MOD;
        
        // Cache the computed result for the current position and step count, then return
        return memo[currPos][steps + 1] = ans; 
    }
}
```

## Interview Tips
- Start by explaining a brute-force recursive approach with 3 choices per step ($3^{\text{steps}}$ time complexity).
- Point out the overlapping subproblems and redundant states to motivate dynamic programming.
- Explicitly discuss space optimization: how the problem constraints (`arrLen` up to $10^6$) mandate reducing the state space using `min(arrLen, steps + 1)`.
- Mention that this can also be implemented bottom-up with space optimized to $O(\text{steps})$ by only keeping track of the previous step's row.

## Revision Checklist
- [ ] Understand why the state space is bounded by `min(arrLen, steps + 1)`.
- [ ] Identify all 3 movement choices and how they affect the position.
- [ ] Properly implement pruning conditions to optimize runtime.
- [ ] Apply modulo operations correctly at every step.
- [ ] Write memoization or bottom-up DP cleanly.

## Similar Problems
- `Climbing Stairs`
- `Knight Dialer`
- `Out of Boundary Paths`
- `Target Sum`

## Tags
`Dynamic Programming` `Memoization` `Recursion`
