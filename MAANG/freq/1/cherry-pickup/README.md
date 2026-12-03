# Cherry Pickup

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Dynamic Programming` `Matrix`  
**Time:** See complexity section  
**Space:** See complexity section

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
Collect the maximum number of cherries by traversing from the top-left to the bottom-right and back to the top-left.
Model the problem as two people simultaneously walking from top-left to bottom-right using 3D dynamic programming to optimize overlapping paths.

## Intuition
The standard approach of going forward and then backward fails because greedy choices on the first trip can block optimal paths for the return trip. 
Instead, we can reframe the problem: two people starting at the top-left $(0,0)$ and moving simultaneously to the bottom-right $(n-1, n-1)$. 
Since both people take the exact same number of steps to reach any cell at distance $k$ ($r_1 + c_1 = r_2 + c_2 = k$), we can deduce the second person's column ($c_2$) from the positions of the other three ($r_1, c_1, r_2$). 
This reduces our state space from 4 dimensions to 3 dimensions $(r_1, c_1, r_2)$. When both people land on the same cell, we
