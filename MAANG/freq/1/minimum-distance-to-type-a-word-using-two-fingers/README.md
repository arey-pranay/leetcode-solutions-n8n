# Minimum Distance To Type A Word Using Two Fingers

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `String` `Dynamic Programming`  
**Time:** O(N \times 26)  
**Space:** O(1)

---

## Solution (java)

```java
class Solution {
    public int minimumDistance(String word) {
        int n = word.length();
        int[] maxSavings = new int[26];// jb resting finger is character pe rkhi thi tb kitni maxSaving mili
        int totalDist = 0;
        for(int i=1;i<n;i++){
            char prev = word.charAt(i-1), curr = word.charAt(i);
            int dist = getDist(prev,curr); //2
            totalDist += dist; //2
            int[] newSavings = maxSavings.clone();
            for(int finger = 0;finger<26;finger++){
                int saving = dist - getDist((char)('A'+finger), curr);
                newSavings[prev-'A'] = Math.max(newSavings[prev-'A'],maxSavings[finger] + saving); //H wali finger resting bna denge
                //newSavings[H] = 2
                //newSavings[A] = 5
            }
            maxSavings = newSavings;
        }
        
        int bestSaving = 0;
        for(int saving : maxSavings){bestSaving = Math.max(bestSaving,saving);}
        return totalDist - bestSaving;
    }
    private int getDist(char c, char d){
        int x = c-'A'; int y = d-'A';
        return Math.abs(x/6 - y/6) + Math.abs(x%6 - y%6);  
    }
}


```

---

---
## Quick Revision
Find the minimum total distance to type a word on a virtual keyboard using two fingers.
Solve it via Dynamic Programming, optimizing by tracking the maximum distance saved when keeping the alternate finger on a specific key.

## Intuition
The "aha moment" comes from reframing the problem: instead of trying to explicitly track the position of both fingers at every step (which would lead to a larger state space), we track the maximum distance *saved* by using the second finger compared to moving just a single finger sequentially for all characters. At any step $i$, one finger must be on the previous character $word[i-1]$. The other finger could be resting on any of the 26 possible keys. By maintaining an array of max savings for each possible resting position of the inactive finger, we reduce the state from two moving fingers down to tracking the best alternative placement.

## Algorithm
1. Initialize `totalDist` to 0 and an array `maxSavings` of size 26 initialized to 0, representing the maximum distance saved for each possible resting position of the inactive finger.
2. Iterate through the word from the second character ($i = 1$ to $n-1$).
3. For each step, calculate the direct Manhattan distance between the previous character `word[i-1]` and the current character `word[i]`, and add it to `totalDist`.
4. Create a clone of `maxSavings` to compute the transitions for the current step.
5. For every possible character (`finger` from 0 to 25), compute the savings gained by using the alternate finger instead of moving the primary finger from `word[i-1]`.
6. Update the `maxSavings` for the position `word[i-1] - 'A'` with the maximum possible accumulated savings.
7. After processing all characters, find the maximum value in `maxSavings` representing the best total savings achieved.
8. Return `totalDist - bestSaving` as the final minimum distance.

## Concept to Remember
- State Space Reduction: Reducing a seemingly multi-state DP problem (two moving entities) into a single-variable DP tracking relative savings.
- Manhattan Distance on a Grid: Mapping 1D character indices to 2D coordinates (rows and columns) using integer division and modulo.
- Greedy vs. DP: Realizing that simple greedy choices fail because decisions impact future finger placements, requiring DP.

## Common Mistakes
- Forgetting to map the 26 capital letters correctly to a 2D grid of width 6 (since the keyboard layout has 6 letters per row).
- Confusing the active finger position with the inactive finger resting position in the DP transition state.
- Failing to clone or properly manage state arrays during DP transitions, leading to in-place contamination of previous states.
- Off-by-one errors when computing distances between adjacent characters in the word loop starting from index 1.

## Complexity Analysis
- Time: $O(N \times 26)$ - We iterate through the word of length $N$, and for each character, we loop through all 26 possible alphabet characters to update the savings state. Since 26 is a constant, this simplifies to $O(N)$.
- Space: $O(1)$ - We maintain fixed-size arrays of size 26 (`maxSavings` and `newSavings`), which require constant extra space regardless of the input word length.

## Commented Code
```java
class Solution {
    public int minimumDistance(String word) {
        // Get the total length of the input word
        int n = word.length();
        // Array to store the max distance saved if the resting finger is on a specific character (0-25 for A-Z)
        int[] maxSavings = new int[26];
        // Variable to accumulate the total sequential distance if typed with only one finger
        int totalDist = 0;
        // Iterate through the word starting from the second character
        for(int i = 1; i < n; i++) {
            // Identify the previous character and the current character to type
            char prev = word.charAt(i - 1), curr = word.charAt(i);
            // Calculate the Manhattan distance moving from the previous character to the current
            int dist = getDist(prev, curr); 
            // Add this direct distance to the total single-finger distance sum
            totalDist += dist; 
            // Create a new savings array for the current step by cloning the previous state
            int[] newSavings = maxSavings.clone();
            // Try placing the inactive/resting finger on every possible letter from 'A' to 'Z'
            for(int finger = 0; finger < 26; finger++) {
                // Calculate how much distance is saved by using the alternate finger instead of the primary
                int saving = dist - getDist((char)('A' + finger), curr);
                // Update the savings for placing the inactive finger at the previous character's position
                newSavings[prev - 'A'] = Math.max(newSavings[prev - 'A'], maxSavings[finger] + saving); 
            }
            // Move to the next state by updating maxSavings with the newly computed values
            maxSavings = newSavings;
        }
        
        // Find the maximum savings achieved across all possible final resting positions of the fingers
        int bestSaving = 0;
        for(int saving : maxSavings) {
            bestSaving = Math.max(bestSaving, saving);
        }
        // The minimum distance is the total naive distance minus the maximum savings found
        return totalDist - bestSaving;
    }
    
    // Helper method to compute the Manhattan distance between two characters on the keyboard grid
    private int getDist(char c, char d) {
        // Convert characters to 0-25 indices
        int x = c - 'A'; 
        int y = d - 'A';
        // Compute Manhattan distance assuming 6 columns per row (standard LeetCode keyboard layout)
        return Math.abs(x / 6 - y / 6) + Math.abs(x % 6 - y % 6);  
    }
}
```

## Interview Tips
- Clarify the keyboard layout dimensions early (e.g., standard QWERTY vs. the 6-columns-per-row grid layout specified in this problem).
- Walk through the state reduction logic clearly to the interviewer: explain why tracking savings is more efficient than tracking coordinates of both fingers.
- Discuss space optimization: explain how cloning the 26-element array keeps space complexity at $O(1)$.
- Be ready to write out the helper function for Manhattan distance cleanly using integer division and modulo.

## Revision Checklist
- [ ] Understand why tracking savings works better than tracking dual-finger coordinates.
- [ ] Memorize the Manhattan distance formula for a 6-column grid (`Math.abs(x/6 - y/6) + Math.abs(x%6 - y%6)`).
- [ ] Trace the DP state transition for a short word like "CAKE".
- [ ] Verify time and space complexities ($O(N)$ time and $O(1)$ space).

## Similar Problems
- `Word Distance II`
- `Minimum Number of Operations to Move All Balls to Each Box`
- `Cheapest Flights Within K Stops`

## Tags
`Array` `Dynamic Programming` `String` `Greedy`
