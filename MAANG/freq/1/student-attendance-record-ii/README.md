# Student Attendance Record Ii

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Dynamic Programming`  
**Time:** O(n)  
**Space:** O(n)

---

## Solution (java)

```java
class Solution {
    int[][][] memo;
    static int MOD = (int) 1e9 + 7; // e => raised to 
    public int checkRecord(int n) {
        memo = new int[2][3][n+1];
        for(int[][] d2 : memo)for(int[]d1 : d2) Arrays.fill(d1,-1);
        return func(0,0,n)%MOD;
    }
    public int func(int A, int L, int left){
        if(A==2 || L==3) return 0;
        if(left==0) return 1;
        if(memo[A][L][left] != -1) return memo[A][L][left];
        return memo[A][L][left--] =(int) (((long)func(A,0,left)%MOD + func(A+1,0,left)%MOD + func(A,L+1,left)%MOD)%MOD);
                                                        //present   + absent               + late
    }
}

```

---

---
## Quick Revision
Given an integer `n`, return the number of all possible attendance records of length `n` that are eligible for an award based on specific absence and late constraints.
Solve this using dynamic programming with memoization by tracking current consecutive absences, consecutive lates, and remaining days.

## Intuition
The "aha moment" is realizing that we don't need to keep track of the entire attendance history of length `n`. Instead, at any given day, the validity of future attendance depends only on three state variables: the number of 'A's accumulated so far, the number of consecutive 'L's ending the current sequence, and the number of days left to process. Because the constraints limit 'A' to strictly less than 2 and consecutive 'L's to strictly less than 3, the state space is very small ($2 \times 3 \times n$), making top-down dynamic programming with memoization feasible.

## Algorithm
1. Initialize a 3D memoization array of size `2` (for A counts 0 and 1) by `3` (for consecutive L counts 0, 1, and 2) by `n + 1` (for days left).
2. Fill the memoization array with `-1` to represent uncalculated states.
3. Define a recursive helper function `func(A, L, left)` where `A` is the count of 'A's, `L` is the count of consecutive 'L's, and `left` is the remaining days.
4. Check base cases: if `A == 2` or `L == 3`, return `0` (invalid record). If `left == 0`, return `1` (valid record found).
5. Check if the current state is already memoized. If so, return the stored value.
6. Recursively sum the results of appending three possible attendance characters for the next day:
   - Present ('P'): resets consecutive Ls to 0 (`func(A, 0, left - 1)`).
   - Absent ('A'): increments A count and resets consecutive Ls to 0 (`func(A + 1, 0, left - 1)`).
   - Late ('L'): increments consecutive Ls and keeps A count same (`func(A, L + 1, left - 1)`).
7. Apply modulo arithmetic at each addition step to prevent integer overflow, store the result in the memo table, and return it.

## Concept to Remember
- State reduction: Identifying that only local constraints matter rather than the full history.
- Top-down Dynamic Programming (Memoization): Caching subproblem results to avoid redundant exponential recursion.
- Modular Arithmetic: Applying modulo addition properties (`(a + b) % MOD`) at each step to handle large results.

## Common Mistakes
- Forgetting to reset the consecutive late count (`L`) when choosing 'P' or 'A'.
- Failing to use `long` casting during intermediate additions, leading to integer overflow before applying modulo.
- Mismanaging the `left` decrement logic, causing off-by-one errors or incorrect states inside the memo table.
- Allocating insufficient sizes for the memoization table dimensions.

## Complexity Analysis
- Time: O(n) - There are $2 \times 3 \times n$ possible unique states, and each state is computed once in constant time.
- Space: O(n) - The recursion call stack and the 3D memoization table require storage proportional to $2 \times 3 \times (n + 1)$.

## Commented Code
```java
class Solution {
    int[][][] memo; // 3D memoization array to cache results for states (A, L, left)
    static int MOD = (int) 1e9 + 7; // Define the modulo constant to prevent integer overflow
    
    public int checkRecord(int n) {
        memo = new int[2][3][n+1]; // Initialize memo table for A (0-1), L (0-2), and left days (0-n)
        // Iterate through all dimensions of the memo array and fill with -1 to indicate uncalculated states
        for(int[][] d2 : memo) {
            for(int[] d1 : d2) {
                Arrays.fill(d1, -1);
            }
        }
        return func(0, 0, n) % MOD; // Start recursion with 0 absences, 0 consecutive lates, and n days left
    }
    
    public int func(int A, int L, int left){
        if(A == 2 || L == 3) return 0; // Base case: Invalid record if 2 absences or 3 consecutive lates occur
        if(left == 0) return 1; // Base case: Valid record successfully constructed for all n days
        if(memo[A][L][left] != -1) return memo[A][L][left]; // Return cached result if already computed
        
        // Compute transitions: Add ways by choosing 'P' (present), 'A' (absent), or 'L' (late)
        // Cast to long during addition to prevent overflow before applying modulo
        return memo[A][L][left] = (int) ( (
                (long) func(A, 0, left - 1) % MOD +       // Choose 'P': A unchanged, L resets to 0, days left decreases by 1
                func(A + 1, 0, left - 1) % MOD +       // Choose 'A': A increments by 1, L resets to 0, days left decreases by 1
                func(A, L + 1, left - 1) % MOD         // Choose 'L': A unchanged, L increments by 1, days left decreases by 1
            ) % MOD );
    }
}
```

## Interview Tips
- Start by explaining the brute-force recursive approach and why it results in $O(3^n)$ time complexity.
- Discuss how to optimize the state parameters and justify why `n` can be up to $10^5$ with DP.
- Mention space optimization possibilities (e.g., iterative DP with rolling arrays) if the interviewer pushes for $O(1)$ space.
- Clearly explain the modulo operations to show attention to overflow edge cases.

## Revision Checklist
- [ ] Understand why history can be compressed into `A` and `L` counts.
- [ ] Define correct base cases for invalid and successful paths.
- [ ] Implement memoization correctly with a 3D structure.
- [ ] Apply modular arithmetic at every addition.

## Similar Problems
- Student Attendance Record I
- Climbing Stairs
- House Robber
- Knight Dialer

## Tags
`Dynamic Programming` `Recursion` `Memoization`
