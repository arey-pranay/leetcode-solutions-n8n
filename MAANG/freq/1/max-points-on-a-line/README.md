# Max Points On A Line

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Hash Table` `Math` `Geometry` `Euclidean Algorithm` `Greatest Common Divisor`  
**Time:** O(N^2 \log(\min(\Delta x, \Delta y)  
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
Iterate through each point as an anchor, compute the simplified slope (using GCD) to every other point, and use a hash map to count frequencies.

## Intuition
The "aha moment" in geometry problems involving lines is realizing that a line is uniquely determined by an anchor point and a slope. If we fix a point $A$ as our anchor, we can calculate the slope between $A$ and every other point $B$ in the set. Points that share the exact same slope relative to $A$ must lie on the same straight line passing through $A$. To avoid floating-point precision issues with division, we represent the slope as a reduced fraction $(dy/dx)$ by dividing both components by their Greatest Common Divisor (GCD).

## Algorithm
1. Handle edge cases: if the number of points $n$ is less than 3, return $n$ directly since 0, 1, or 2 points always form a valid line.
2. Initialize a variable `ans` to store the global maximum number of points on any single line.
3. Loop through each point $i$ from $0$ to $n-1$, treating points[i] as the anchor point $(x_1, y_1)$.
4. For each anchor point $i$, initialize a hash map to store slope frequencies and a local `max` variable.
5. Loop through all subsequent points $j$ from $i+1$ to $n-1$ to form pairs with the anchor point.
6. Calculate the differences $dy = y_2 - y_1$ and $dx = x_2 - x_1$.
7. Compute the greatest common divisor of $dx$ and $dy$ using the Euclidean algorithm, then reduce $dx$ and $dy$ by dividing them by the GCD.
8. Store the reduced slope representation (e.g., as a concatenated string "dy,dx") in the hash map and increment its frequency count.
9. Update the local `max` with the highest frequency found for the current anchor.
10. After checking all pairs for anchor $i$, update `ans` with `max + 1` (accounting for the anchor point itself), and repeat until all points have been used as anchors.

## Concept to Remember
- **Slope Reduction via GCD:** Using reduced fractions eliminates floating-point inaccuracy caused by division.
- **Handling Sign Consistency:** Standardizing the GCD and signs ensures that directional variations $(-dy/-dx$ vs $dy/dx)$ correctly map to the same slope.
- **Time-Space Tradeoff:** Utilizing a hash map per anchor allows us to count collinear points efficiently in $O(N^2)$ time.

## Common Mistakes
- Using floating-point division (like `(double)dy / dx`) for slopes, leading to precision bugs and incorrect groupings.
- Forgetting to add `+1` to the hash map frequency result to include the anchor point itself.
- Failing to handle duplicate points (points with identical coordinates), which can distort slope calculations if not pre-filtered.
- Not resetting the hash map for every new anchor point.

## Complexity Analysis
- Time: $O(N^2 \log(\min(\Delta x, \Delta y)))$ - We have a nested loop running in $O(N^2)$ iterations, and inside the loop, we compute the GCD, which takes logarithmic time proportional to the values of $\Delta x$ and $\Delta y$.
- Space: $O(N)$ - For each anchor point, we store slopes in a hash map which can contain up to $N - i - 1$ entries.

## Commented Code
```java
class Solution {
    public int maxPoints(int[][] points) {
        // Get the total number of points in the input array
        int n = points.length;
        // If there are fewer than 3 points, all points trivially lie on the same line
        if(n < 3) return n;
        // Initialize the global maximum answer to the minimum possible integer value
        int ans = Integer.MIN_VALUE;
        
        // Iterate through each point, treating it as the anchor point
        for(int i = 0; i < n; i++) {
            // Extract the coordinates of the current anchor point
            int x1 = points[i][0], y1 = points[i][1];
            // Track the maximum number of points collinear with the current anchor
            int max = Integer.MIN_VALUE;
            // Hash map to store the frequency of each reduced slope relative to anchor i
            HashMap<String, Integer> hm = new HashMap<>();
            
            // Compare the anchor point with all subsequent points to avoid duplicate pairs
            for(int j = i + 1; j < n; j++) {
                // Extract the coordinates of the target point
                int x2 = points[j][0], y2 = points[j][1];
                // Calculate the vertical and horizontal differences
                int dy = y2 - y1, dx = x2 - x1;
                // Find the greatest common divisor to reduce the fraction
                int gcd = gcdOf(dx, dy);
                // Divide dx and dy by their GCD to obtain the canonical slope representation
                dy /= gcd; 
                dx /= gcd;
                // Convert the reduced slope components into a unique string key
                String slope = dy + "," + dx;
                // Increment the frequency of this slope in the hash map
                hm.put(slope, hm.getOrDefault(slope, 0) + 1);
                // Update the local maximum for the current anchor point
                max = Math.max(max, hm.get(slope));                
            }
            // Update the global answer, adding 1 to account for the anchor point itself
            ans = Math.max(ans, max + 1);
        }
        // Return the maximum number of points found on any single line
        return ans;
    }
    
    // Helper method to compute the Greatest Common Divisor using the Euclidean algorithm
    public int gcdOf(int a, int b){ 
        // Base case: if b becomes 0, a is the GCD
        if(b == 0) return a;
        // Recursive step: compute GCD of b and remainder of a divided by b
        return gcdOf(b, a % b);
    }
}
```

## Interview Tips
- Clarify whether input arrays can contain duplicate points, as this implementation naturally groups duplicates if they share the exact same coordinates (giving a slope of `0,0`).
- Explain why GCD is chosen over float division proactively to impress the interviewer with numerical stability awareness.
- Walk through a small dry-run example (e.g., 3 points) to demonstrate how the hash map aggregates slopes relative to a moving anchor.

## Revision Checklist
- [ ] Understand why we fix one point and compute slopes to all other points.
- [ ] Remember to use GCD to reduce slopes instead of floats.
- [ ] Recall that the final answer requires adding `+1` to the max map value.
- [ ] Know how the Euclidean algorithm for GCD functions.

## Similar Problems
- `Line Reflection`
- `Best Line`
- `Minimum Lines to Represent a Line Chart`

## Tags
`Array` `Hash Map` `Math` `Geometry` `Number Theory`
