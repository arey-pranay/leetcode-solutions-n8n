# Number Of Ways To Stay In The Same Place After Some Steps

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Dynamic Programming`  
**Time:** O(\text{min}(n, s)  
**Space:** O(\text{min}(n, s)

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
Find the number of ways to make a sequence of movements that returns to the starting index after a given number of steps within array bounds.
Solve this using dynamic programming with memoization, tracking current position and remaining steps while optimizing space since you cannot travel further than the total steps.

## Intuition
The "aha moment" comes from realizing that with `steps` available, you can never travel further than `steps / 2` away from the start index and still make it back in time. Therefore, the effective array length is bounded by `min(arrLen, steps + 1)`. At every step, you have three choices: stay put, move left, or move right. By defining state purely by our current position and remaining steps, we can avoid recomputing overlapping subproblems using memoization.

## Algorithm
1. Determine the maximum reachable distance, which is capped at `Math.min(arrLen, steps + 1)`, to bound the state space.
2. Initialize a 2D memoization table with `-1` for dimensions `(max_position x steps)`.
3. Define a recursive helper function `func(left, right, steps, arrLen)` where `currPos = right - left`.
4. Check base cases and pruning conditions:
   - If `currPos < 0`, `currPos >= arrLen`, or remaining steps are insufficient to return (`currPos > steps`), return `0`.
   - If `steps == 0`, return `1` if `currPos == 0` (or `left == right`), else `0`.
   - If the state is already computed in the memo table, return the stored result.
5. Recursively compute the sum of ways by taking all three valid actions (move left, move right, stay), taking modulo `10^9 + 7` at each addition to prevent integer overflow.
6. Store the result in the memo table and return it.

## Concept to Remember
- State Reduction: Bounding the state space using constraints (`currPos <= steps`).
- Dynamic Programming with Memoization: Top-down approach handling overlapping subproblems efficiently.
- Modular Arithmetic: Applying modulo at every addition step to prevent integer overflow.

## Common Mistakes
- Not bounding the array length to the number of steps, leading to excessively large memoization tables and potential `OutOfMemoryError`.
- Forgetting to prune branches where remaining steps are less than the current distance from index 0.
- Missing modulo operations on intermediate additions, causing integer overflow.
- Incorrect base case handling when `steps == 0`.

## Complexity Analysis
- Time: $O(\text{min}(n, s) \times s)$ - where $n$ is `arrLen` and $s$ is `steps`. There are at most $\text{min}(n, s) \times s$ unique states, and each state takes $O(1)$ transitions.
- Space: $O(\text{min}(n, s) \times s)$ - required to store the memoization table and recursion call stack of depth $O(s)$.

## Commented Code
```java
class Solution {
    // Define the modulo constant as specified in the problem statement
    int MOD = (int)1e9 + 7;
    // Declare a memoization table to cache results of subproblems
    int[][] memo;
    
    public int numWays(int steps, int arrLen) {
        // Optimization: We can never travel further than the number of steps.
        // So the effective length is min(arrLen, steps + 1).
        memo = new int[Math.min(arrLen, steps + 1)][steps + 1];
        
        // Initialize the memoization table with -1 to indicate unvisited states
        for(int[] temp : memo) Arrays.fill(temp, -1);
        
        // Start recursion from position 0 (left=0, right=0) with full steps available
        return func(0, 0, steps, arrLen) % MOD;
    }
    
    private int func(int left, int right, int steps, int arrLen){
        // Calculate the current absolute position from the start
        int currPos = right - left;
        
        // Pruning checks: 
        // 1. currPos < 0: out of bounds on the left
        // 2. currPos >= arrLen: out of bounds on the right
        // 3. currPos - steps > 0: not enough steps left to return to index 0
        if(currPos < 0 || currPos >= arrLen || currPos - steps > 0) return 0;
        
        // Base case: if no steps are left, check if we successfully returned to position 0
        if(steps == 0) return left == right ? 1 : 0;
        
        // Return cached result if this state has already been computed
        if(memo[currPos][steps] != -1) return memo[currPos][steps];
        
        // Decrement the available steps for the next recursive branches
        steps--;
        int ans = 0;
        
        // Choice 1: Move left (increment left pointer)
        ans = (ans + func(left + 1, right, steps, arrLen) % MOD) % MOD; 
        
        // Choice 2: Move right (increment right pointer)
        ans = (ans + func(left, right + 1, steps, arrLen) % MOD) % MOD;
        
        // Choice 3: Stay in place (keep both pointers unchanged)
        ans = (ans + func(left, right, steps, arrLen) % MOD) % MOD; 
        
        // Memoize the computed answer for the current position and step count, then return
        return memo[currPos][steps + 1] = ans; 
    }
}
```

## Interview Tips
- Mention the state space optimization right away—interviewers love candidates who notice that `arrLen` can be up to $10^6$, meaning a straightforward $O(\text{arrLen} \times \text{steps})$ table will result in Memory Limit Exceeded.
- Discuss how to transition from top-down memoization to bottom-up dynamic programming if asked for space optimization (reducing space to $O(\text{min}(n, s))$).
- Explicitly state why the pruning condition `currPos - steps > 0` works to show strong analytical thinking.

## Revision Checklist
- [ ] Bounded the array length by `steps + 1`
- [ ] Included pruning for unreachable positions due to step limits
- [ ] Handled base cases when `steps == 0`
- [ ] Applied modulo arithmetic at every addition step
- [ ] Utilized memoization to prevent redundant calculations

## Similar Problems
- `Knight Probability in Chessboard`
- `Out of Boundary Paths`
- `Climbing Stairs`

## Tags
`Dynamic Programming` `Memoization` `Recursion` `Math`
