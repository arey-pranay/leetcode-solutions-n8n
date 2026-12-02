# Max Points On A Line

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Hash Table` `Math` `Geometry` `Euclidean Algorithm` `Greatest Common Divisor`  
**Time:** O(N^2 \log(\text{coord})  
**Space:** O(N)

---

## Solution (java)

```java
class Solution {
    public int maxPoints(int[][] points) {
        //normalize the slope using divide by gcd(hcf)
        int n = points.length;
        if(n<3) return n;
        int ans = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int x1 = points[i][0], y1 = points[i][1];
            int max = Integer.MIN_VALUE;
            HashMap<String, Integer> hm = new HashMap<>();
            for(int j=i+1;j<n;j++){
                int x2 = points[j][0], y2 = points[j][1];
                int dy= y2-y1, dx= x2-x1;
                int gcd = gcdOf(dx,dy);
                dy /= gcd; dx /= gcd;
                String slope = dy+","+dx;
                hm.put(slope,hm.getOrDefault(slope,0)+1);
                max = Math.max(max, hm.get(slope));                
            }
            ans = Math.max(ans,max+1);
        }
        return ans;
    }
    // hum saare points ka slope dekh rhe hai , agr vo reduce hokr same hogye to same line hai other wise not mtlb x1y1 x1y2 sb points ko sb se
    public int gcdOf(int a, int b){ 
        if(b==0) return a;
        return gcdOf(b,a%b);
    }
}
```

---

---
## Quick Revision
Given an array of 2D points, find the maximum number of points that lie on the same straight line.
Iterate through each point as an anchor and use a hash map to count reduced slopes to other points, keeping track of the global maximum.

## Intuition
The "aha moment" is realizing that geometry problems involving lines can be simplified by fixing one point as an anchor and calculating the relative slopes from this anchor to all other points. If multiple points share the exact same slope relative to the anchor point, they must be collinear with it. To avoid floating-point precision issues that arise from division, we represent slopes as reduced fractions (e.g., `dy/dx`) by dividing both components by their Greatest Common Divisor (GCD).

## Algorithm
1. Handle edge cases: If the number of points is less than 3, return the number of points directly since 1 or 2 points always form a straight line.
2. Initialize an answer variable `ans` to hold the maximum points found on any line.
3. Outer Loop: Iterate through each point `i` from `0` to `n-1`, treating `points[i]` as the anchor point.
4. For each anchor point, initialize a hash map to store frequencies of each slope and a local `max` variable.
5. Inner Loop: Iterate through all subsequent points `j` from `i+1` to `n-1`.
6. Calculate the differences `dy = y2 - y1` and `dx = x2 - x1`.
7. Compute the Greatest Common Divisor (GCD) of `dx` and `dy`, then divide both `dx` and `dy` by the GCD to normalize the slope.
8. Construct a string key representing the reduced slope and increment its frequency in the hash map, updating the local `max`.
9. After the inner loop completes, update the global `ans` with `max + 1` (to account for the anchor point itself).
10. Return `ans` after checking all anchor points.

## Concept to Remember
- **Slope Representation**: Representing slopes using reduced fraction pairs `(dy, dx)` instead of floating-point division to avoid precision errors.
- **Greatest Common Divisor (GCD)**: Using the Euclidean algorithm to simplify fractions to a canonical form.
- **Anchor Point Technique**: Reducing an $O(N^3)$ all-pairs geometry check down to $O(N^2)$ by fixing one reference point at a time.

## Common Mistakes
- Using floating-point division for slopes, which leads to precision errors and failed test cases due to rounding.
- Forgetting to account for duplicate points or points with $dx = 0$ and $dy = 0$.
- Forgetting to add `1` to the max frequency found in the hash map to include the anchor point itself.
- Not resetting the hash map for each new anchor point.

## Complexity Analysis
- Time: $O(N^2 \log(\text{coord}))$ - The outer loop runs $N$ times and the inner loop runs roughly $N/2$ times on average. Inside the inner loop, computing the GCD takes logarithmic time relative to the coordinate values.
- Space: $O(N)$ - The hash map stores at most $N-1$ unique slopes for each anchor point iteration.

## Commented Code
```java
class Solution {
    public int maxPoints(int[][] points) {
        // Get the total number of points in the array
        int n = points.length;
        // If there are fewer than 3 points, all points trivially lie on the same line
        if(n < 3) return n;
        // Initialize the global maximum answer to the lowest possible value
        int ans = Integer.MIN_VALUE;
        // Outer loop: pick each point one by one to act as our anchor/reference point
        for(int i = 0; i < n; i++) {
            // Extract the coordinates of the current anchor point
            int x1 = points[i][0], y1 = points[i][1];
            // Track the maximum number of points sharing a slope with the current anchor
            int max = Integer.MIN_VALUE;
            // Hash map to store the frequency of each unique slope relative to anchor i
            HashMap<String, Integer> hm = new HashMap<>();
            // Inner loop: compare the anchor point with all subsequent points
            for(int j = i + 1; j < n; j++) {
                // Extract the coordinates of the target point
                int x2 = points[j][0], y2 = points[j][1];
                // Calculate the vertical and horizontal distance differences
                int dy = y2 - y1, dx = x2 - x1;
                // Find the greatest common divisor to reduce the slope fraction
                int gcd = gcdOf(dx, dy);
                // Divide both differences by GCD to get the canonical reduced slope
                dy /= gcd; 
                dx /= gcd;
                // Create a string representation of the slope to use as a hash map key
                String slope = dy + "," + dx;
                // Increment the frequency count for this slope
                hm.put(slope, hm.getOrDefault(slope, 0) + 1);
                // Update the local maximum for the current anchor point
                max = Math.max(max, hm.get(slope));                
            }
            // Update the global answer with max points on a line + 1 (the anchor point itself)
            ans = Math.max(ans, max + 1);
        }
        // Return the final maximum points found on any single line
        return ans;
    }
    
    // Helper method to compute the Greatest Common Divisor using the Euclidean algorithm
    public int gcdOf(int a, int b){ 
        // Base case: if b is 0, a is the gcd
        if(b == 0) return a;
        // Recursive step: apply Euclidean algorithm
        return gcdOf(b, a % b);
    }
}
```

## Interview Tips
- Clarify handling of duplicate points early in the interview; mention that the GCD approach naturally handles duplicates if we ensure standard normalization (though standard GCD with 0 works, identical points produce `0,0` which acts as a valid unique key).
- Explain *why* you avoid floating-point division immediately to demonstrate engineering maturity regarding precision bugs.
- Walk through a small manual example (e.g., 3 points) to show how the anchor point and hash map interact.

## Revision Checklist
- [ ] Do you understand why we use a reduced fraction instead of a float for slopes?
- [ ] Can you implement the Euclidean GCD algorithm from scratch without hesitation?
- [ ] Do you remember to add `1` for the anchor point at the end of each outer loop iteration?
- [ ] Can you explain the $O(N^2)$ time complexity breakdown?

## Similar Problems
- `Line Reflection`
- `Best Line`
- `Minimum Lines to Represent a Line Chart`

## Tags
`Array` `Hash Map` `Math` `Geometry`
