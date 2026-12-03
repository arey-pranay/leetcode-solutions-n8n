# Cherry Pickup

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Dynamic Programming` `Matrix`  
**Time:** O(N^3)  
**Space:** O(N^3)

---

## Solution (java)

```java
class Solution {
    int[][][] memo; int[][] grid;
    int n; 
    
    // 2 bnde hai 1 & 2
    // after k steps, r1+c1 = r2+c2 = k. (kyuki har step me har kisi ka 1 step increment hoga, either in r or c.)
    // if r1=r2 then always c1=c2
    // so 1 of them is derivable if we know the other 3. let's say c2 = r1+c1-r2
    // we need 2 independeantly explored path, and whenever a cell is shared, we will count it only once.
    public int cherryPickup(int[][] g) {
        //0 -> going, 1 -> coming
        n = g.length;
        grid = g;
        memo = new int[n][n][n];
        for(int[][] d2 : memo) for(int[] d1 : d2) Arrays.fill(d1,-1);
        return Math.max(0,travel(0,0,0));
    }
    public int travel(int r1, int c1, int r2){
        int c2 = r1+c1-r2;
        if(r1==n || c1==n || r2==n || c2==n || grid[r1][c1]==-1 || grid[r2][c2] == -1) return Integer.MIN_VALUE;
        if(r1 == n-1 && c1 == n-1) return grid[r1][c1]; // in this case automatically r2=n-1 and c2=n-1
        if(memo[r1][c1][r2] != -1) return memo[r1][c1][r2];
        int cherry = grid[r1][c1];
        if(r1 != r2) cherry += grid[r2][c2];  //(r1=r2 => c1=c2)
        
        return memo[r1][c1][r2] = cherry + Math.max(
            Math.max(
                travel(r1+1,c1,r2+1),  //both down 
                travel(r1+1,c1,r2)  //down and right
            ),
            Math.max(
                travel(r1,c1+1,r2+1),  // both right
                travel(r1,c1+1,r2)  // right and down
            )
        );
    }
}

  // if(comingBack == 0){
        //     if(x==n || y==n || grid[x][y] == -1) return Integer.MIN_VALUE;
        //     int temp = grid[x][y];
        //     int ans = 0;
        //     if(temp==1) grid[x][y] = 3;
        //     if(x==n-1 && y==n-1) ans = temp%2 +travel(x,y,1);
        //     else ans = temp%2 + Math.max(travel(x+1,y,0),travel(x,y+1,0));
        //     if(grid[x][y]==3) grid[x][y] = 1;
        //     return ans;
        // } else {
        //     if(x==-1 || y==-1 || grid[x][y] == -1) return Integer.MIN_VALUE;
        //     if(x==0 && y==0) return grid[x][y]%3;
        //     return grid[x][y]%3 + Math.max(travel(x-1,y,1),travel(x,y-1,1));
        // }
```

---

---
## Quick Revision
Maximizes the total cherries collected by traveling from the top-left to the bottom-right and back to the top-left.
Optimizes the process by simulating two simultaneous paths forward from the top-left to the bottom-right using 3D dynamic programming.

## Intuition
The problem asks to go from (0,0) to (N-1,N-1) and then back from (N-1,N-1) to (0,0), picking up cherries. 
Instead of thinking of a round trip (which causes state tracking issues regarding already-collected cherries), reframe it as **two people starting simultaneously at (0,0)** and walking toward (N-1,N-1). 
Since both people take the exact same number of steps $k$ to reach any position ($r_1 + c_1 = r_2 + c_2 = k$), we can eliminate the fourth variable ($c_2$) because it is strictly dependent on the other three ($r_1, c_1, r_2$). When both people land on the same cell, we only count the cherry once, avoiding double counting.

## Algorithm
1. Initialize the grid dimensions $n$ and create a 3D memoization table `memo` of size $n \times n \times n$ initialized to `-1`.
2. Invoke the recursive function `travel(r1, c1, r2)` starting at coordinates `(0, 0, 0)`.
3. Inside `travel`, derive `c2` using the invariant equation: $c_2 = r_1 + c_1 - r_2$.
4. Check boundary conditions: if either person goes out of bounds ($n$) or hits a thorn (`-1`), return `Integer.MIN_VALUE`.
5. Check the base case: if both reach the destination `(n-1, n-1)`, return the value of `grid[n-1][n-1]`.
6. Return the memoized result if `memo[r1][c1][r2]` has already been computed.
7. Calculate the current cherries collected: take `grid[r1][c1]`, and add `grid[r2][c2]` only if both positions are distinct ($r_1 \neq r_2$ or $c_1 \neq c_2$).
8. Recursively explore all 4 combined movement choices: both down, person 1 down and person 2 right, person 1 right and person 2 down, and both right.
9. Take the maximum of these 4 choices, add the current cherries, store the result in the memoization table, and return it.

## Concept to Remember
- **State Compression via Synchronization:** Converting a return trip into two simultaneous forward trips reduces time complexity significantly.
- **Invariant Reduction:** Using the step-count invariant ($r_1 + c_1 = r_2 + c_2$) to reduce a 4-variable state space to 3 variables.
- **Overlapping Subproblems with Constraint Handling:** Managing shared resources (cells with cherries) so they are not double-counted when paths intersect.

## Common Mistakes
- Trying to solve the problem by running a path-finding algorithm forward and then another one backward independently (greedy approaches fail here).
- Forgetting to account for shared cells, leading to double-counting of cherries when both people are at the same grid cell.
- Forgetting to return `0` if the maximum collected cherries is negative (meaning no valid path exists).
- Incorrectly handling out-of-bounds checks or hitting obstacles (`-1`) which can cause `ArrayIndexOutOfBoundsException` or invalid path additions.

## Complexity Analysis
- Time: $O(N^3)$ - There are $N^3$ unique states defined by $(r_1, c_1, r_2)$, and each state transitions to 4 choices in $O(1)$ time.
- Space: $O(N^3)$ - The 3D memoization table `memo[n][n][n]` consumes $N^3$ space alongside the recursive call stack depth of $O(N)$.

## Commented Code
```java
class Solution {
    int[][][] memo; // 3D memoization table to store results of overlapping subproblems (r1, c1, r2)
    int[][] grid;   // Reference to the grid containing cherries (1) and thorns (-1)
    int n;          // Dimension of the square grid
    
    public int cherryPickup(int[][] g) {
        n = g.length; // Store the grid size
        grid = g;     // Initialize the grid reference
        memo = new int[n][n][n]; // Initialize 3D memo table with dimensions n x n x n
        for(int[][] d2 : memo) for(int[] d1 : d2) Arrays.fill(d1, -1); // Fill memo table with -1 to denote uncalculated states
        return Math.max(0, travel(0, 0, 0)); // Start travel from (0,0) for person 1 and r2=0 for person 2; return 0 if max is negative
    }

    public int travel(int r1, int c1, int r2) {
        int c2 = r1 + c1 - r2; // Derive c2 dynamically because both people take the same number of steps (r1+c1 == r2+c2)
        
        // Base case 1: Check if any of the coordinates go out of bounds or hit an obstacle (-1)
        if(r1 == n || c1 == n || r2 == n || c2 == n || grid[r1][c1] == -1 || grid[r2][c2] == -1) 
            return Integer.MIN_VALUE; // Return minimum value to signify an invalid path
            
        // Base case 2: If person 1 reaches the bottom-right corner, person 2 is also guaranteed to reach it
        if(r1 == n - 1 && c1 == n - 1) 
            return grid[r1][c1]; // Return the cherry value at the destination cell
            
        // Return memoized result if it has already been computed to avoid redundant calculations
        if(memo[r1][c1][r2] != -1) 
            return memo[r1][c1][r2];
            
        int cherry = grid[r1][c1]; // Collect cherries from person 1's current cell
        
        // If both people are on different cells, collect cherries from person 2's cell as well
        if(r1 != r2) { 
            cherry += grid[r2][c2]; 
        }
        
        // Explore all 4 possible movement combinations for the two people and pick the maximum cherries collected
        return memo[r1][c1][r2] = cherry + Math.max(
            Math.max(
                travel(r1 + 1, c1, r2 + 1),  // Person 1 goes down, Person 2 goes down
                travel(r1 + 1, c1, r2)       // Person 1 goes down, Person 2 goes right
            ),
            Math.max(
                travel(r1, c1 + 1, r2 + 1),  // Person 1 goes right, Person 2 goes down
                travel(r1, c1 + 1, r2)       // Person 1 goes right, Person 2 goes right
            )
        );
    }
}
```

## Interview Tips
- Start by explaining why the greedy or two-pass approach fails (since the optimal path forward doesn't guarantee an optimal return path).
- Clearly explain the state reduction technique: how the 4th variable $c_2$ is deduced using $r_1 + c_1 - r_2$.
- Discuss space optimization during follow-up questions (though space can theoretically be optimized to $O(N^2)$ using layer-by-layer DP, the 3D memoization approach is clean and usually accepted).

## Revision Checklist
- [ ] Understand why round trips can be transformed into dual simultaneous paths.
- [ ] Derive the step-count invariant equation $r_1 + c_1 = r_2 + c_2$.
- [ ] Handle duplicate cell picking logic when $r_1 == r_2$ and $c_1 == c_2$.
- [ ] Implement memoization correctly to satisfy constraints within time limits.

## Similar Problems
- `Cherry Pickup II`
- `Minimum Path Sum`
- `Unique Paths`

## Tags
`Dynamic Programming` `Matrix` `Recursion`
