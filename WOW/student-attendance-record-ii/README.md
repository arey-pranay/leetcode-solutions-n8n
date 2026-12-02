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
Given an integer `n`, find the number of all possible attendance records of length `n` that are eligible for an award based on absence and late counts.
Solve it using dynamic programming with memoization, tracking the count of remaining days, consecutive lates, and total absences.

## Intuition
The "aha moment" is realizing that we don't need to generate or store the entire string of attendance records to count valid sequences. Instead, we only need to track three state variables at any point: the number of days remaining (`left`), the number of 'A's used so far (`A`), and the number of consecutive 'L's ending the current sequence (`L`). Since the maximum allowed 'A's is less than 2 and 'L's is less than 3, the state space is bounded by a small, constant dimension for 'A' and 'L', making top-down dynamic programming with memoization extremely efficient.

## Algorithm
1. Initialize a 3D memoization array of size `[2][3][n+1]` filled with `-1` to store intermediate subproblem results.
2. Define a recursive helper function `func(A, L, left)` that computes the number of valid sequences given `A` absences, `L` consecutive lates, and `left` days remaining.
3. Check base cases: if absences `A` equals 2 or consecutive lates `L` equals 3, the record is invalid, return `0`. If remaining days `left` equals 0, a valid sequence is found, return `1`.
4. Check if the current state `(A, L, left)` is already computed in the memoization table; if so, return the stored value.
5. Recursively compute the sum of three valid choices for the next day:
   - Append 'P' (Present): Reset consecutive lates to `0`, absences `A` remains the same, decrement `left`.
   - Append 'A' (Absent): Increment absences `A` to `A + 1`, reset consecutive lates to `0`, decrement `left`.
   - Append 'L' (Late): Absences `A` remains the same, increment consecutive lates to `L + 1`, decrement `left`.
6. Take the sum of all three choices modulo `10^9 + 7`, memoize the result, and return it.

## Concept to Remember
- Dynamic Programming on Strings / State Machines
- Top-down Memoization with bounded state spaces
- Modular arithmetic to prevent integer overflow during additions

## Common Mistakes
- Forgetting to reset consecutive lates to `0` when choosing 'P' or 'A'.
- Not applying the modulo operation at each addition step, leading to integer overflow.
- Incorrect dimensions for the memoization table, causing `ArrayIndexOutOfBoundsException`.
- Modifying state variables inline in recursive calls without careful tracking, leading to off-by-one errors in recursion arguments.

## Complexity Analysis
- Time: O(n) - There are 2 * 3 * (n + 1) unique states, and each state is computed once in constant time O(1).
- Space: O(n) - The 3D memoization array takes O(2 * 3 * n) space, and the recursion stack depth goes up to O(n).

## Commented Code
```java
class Solution {
    int[][][] memo; // 3D array to store results of subproblems: [absences][consecutive lates][days left]
    static int MOD = (int) 1e9 + 7; // Modulo constant to prevent integer overflow
    public int checkRecord(int n) {
        memo = new int[2][3][n+1]; // Initialize memoization table for A < 2, L < 3, and n days left
        for(int[][] d2 : memo)for(int[]d1 : d2) Arrays.fill(d1,-1); // Fill memo table with -1 to indicate uncalculated states
        return func(0,0,n)%MOD; // Start recursion with 0 absences, 0 consecutive lates, and n days remaining
    }
    public int func(int A, int L, int left){
        if(A==2 || L==3) return 0; // Base case: invalid record if 2 absences or 3 consecutive lates
        if(left==0) return 1; // Base case: valid record found if all days are successfully processed
        if(memo[A][L][left] != -1) return memo[A][L][left]; // Return memoized result if already calculated
        return memo[A][L][left--] =(int) (((long)func(A,0,left)%MOD + func(A+1,0,left)%MOD + func(A,L+1,left)%MOD)%MOD);
        // Calculate choices: choice 'P' (func(A,0,left)), choice 'A' (func(A+1,0,left)), choice 'L' (func(A,L+1,left))
        // Apply modulo addition, store in memo table, and decrement left
    }
}
```

## Interview Tips
- Clarify the constraints on `n` early. If `n` is very large (e.g., $10^9$), matrix exponentiation or optimization to O(log n) would be required, but for standard constraints, O(n) DP is acceptable.
- Clearly explain how the three state variables (`A`, `L`, `left`) capture the problem constraints completely.
- Discuss space optimization potential: since the current day only depends on the previous day, space could theoretically be reduced to O(1), though the 3D memo table is much easier to write and explain.

## Revision Checklist
- [ ] Understand why we track `A` and `L` as state variables.
- [ ] Write the base cases correctly for invalid states and completion.
- [ ] Ensure consecutive lates reset to 0 when 'P' or 'A' is chosen.
- [ ] Apply `MOD` consistently to avoid arithmetic overflows.
- [ ] Verify memoization table dimensions match state bounds.

## Similar Problems
- `Student Attendance Record I`
- `House Robber`
- `Knight Dialer`

## Tags
`Dynamic Programming` `Memoization` `Recursion`
