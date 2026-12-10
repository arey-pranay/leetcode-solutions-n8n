# Permutation Sequence

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Math` `Recursion`  
**Time:** O(n^2)  
**Space:** O(n)

---

## Solution (java)

```java
//Contri se pta chlega ki 1 number ka start hona uss pure permutaions m kitna contribute kr rha hai , jese 123 m 1 2 kr rha hai : 123 aur 132.
class Solution {
    public String getPermutation(int n, int k) {
        if(--k==0 && n==1) return "1";
        List<Integer> available = new ArrayList<>();
        for(int i=1;i<=n;i++) available.add(i);
        return String.valueOf(solve(available, k, n-1, factOf(n-1), 0));
    }
    private int solve(List<Integer> available, int k, int choices, int contri, int ans){
        if(choices==0) return ans*10 + available.get(0); 
        int digit = available.remove(k/contri);
        return solve(available, k%contri, choices-1, contri/choices, ans*10 + digit);
    }
    private int factOf(int n){return n==1 ? 1 : n*factOf(n-1);}
}

// choices- first number fix krna hai, fir humko usko basis pe group btana hai
// factorial- pehla number fix kra, then n-1 choices then n-2 choices, etc etc
// digit-  // n=4 hai, then contri 6 hai (by each number), if k<6, then digit 1, 6 se 12 digit 2, 12 se 18 digit
// k - // ki humne kitne permutations cross krdiye hai, ki ab smaller group me konsa position chahiye , example 1-12 m se pehle 12th nikalna hai pr ab 7-12 m se 6th waala hai 12 
// contri and choices - // ab choices (n-1)! ki jagah (n-2)! and so on, kyuki 1234 m se 1 fix hogya 234 ka permutation check hoga ab and phie 12 fix 34 ka permute and ese hi
   
        // n numbers ki, kth permutation
        // in n=3
        // 1->2
        // 2->2
        // 3->2
        // in n=4
        // 1234
        // 1243
        // 1324
        // 1342
        // 1423
        // 1432
        
        
// Iterative Version:
//   if(--k==0 && n==1) return "1";
//         int choices = n-1; // first number fix krna hai, fir humko usko basis pe group btana hai
//         int contri = factOf(choices);  //pehla number fix kra, then n-1 choices then n-2 choices, etc etc
//         int ans = 0;
//         List<Integer> nums = new ArrayList<>();
//         for(int i=1;i<=n;i++) nums.add(i);
//         while(choices>0){
//             int digit = nums.remove(k/contri);
//             k = k%contri; // ki humne kitne permutations cross krdiye hai
//             contri /= choices--;
//             ans *= 10; ans+= digit;
//         }
//         ans *= 10; ans+= nums.get(0);
//         return String.valueOf(ans);
```

---

---
## Quick Revision
Finds the $k$-th permutation sequence of numbers from $1$ to $n$ without generating all permutations.
Solves the problem mathematically by using factorial groupings to determine each digit step-by-step in $O(n^2)$ time.

## Intuition
The "aha moment" comes from realizing that all permutations starting with a specific first digit are grouped together in blocks of $(n-1)!$. Instead of generating every permutation sequentially (which would take $O(n!)$ time), we can divide $k$ by the factorial of the remaining choices to directly find the index of the correct leading digit. Once that digit is chosen and removed, the problem reduces to finding the $(k \pmod{\text{factorial}})$-th permutation for the remaining $n-1$ digits.

## Algorithm
1. Convert $k$ to 0-indexed by decrementing it by 1 ($k = k - 1$).
2. Pre-populate a list of available numbers from $1$ to $n$.
3. Compute the factorial of $n-1$, which represents the number of permutations each leading digit contributes.
4. Recursively or iteratively determine each digit by finding the index `k / contribution` in the list of available numbers.
5. Update $k$ to the remainder using `k % contribution` and update the contribution value for the next position by dividing it by the number of remaining choices.
6. Append the selected digit to the result and remove it from the available numbers list.
7. Repeat until all choices are exhausted and concatenate the final remaining number.

## Concept to Remember
- **Factorial Number System (Lehmer Code):** Representing numbers using factorials of decreasing bases to index permutations directly.
- **Combinatorial Grouping:** Breaking down a large search space into equal-sized blocks where each block corresponds to a fixed prefix.
- **In-place List Shrinking:** Maintaining available elements using a dynamic array where removal takes $O(n)$ time per step.

## Common Mistakes
- Forgetting to convert $k$ to 0-indexed, leading to off-by-one errors in division and modulo operations.
- Using integer overflow when $n$ is large (though LeetCode constraints usually keep $n \le 9$, making standard integers sufficient).
- Miscalculating the factorial contribution step for the remaining choices.
- Failing to handle the base case where $n=1$ correctly.

## Complexity Analysis
- Time: $O(n^2)$ - We iterate $n$ times, and inside the loop, removing an element from the dynamic list takes $O(n)$ time.
- Space: $O(n)$ - To store the list of available numbers and the recursion stack (or iterative variables).

## Commented Code
```java
class Solution {
    public String getPermutation(int n, int k) {
        // Convert k to 0-indexed; if n=1 and k=1, 0-indexed k becomes 0 and we return "1" immediately.
        if(--k==0 && n==1) return "1";
        // Create a list to hold the available digits from 1 to n.
        List<Integer> available = new ArrayList<>();
        // Populate the list with numbers in ascending order.
        for(int i=1;i<=n;i++) available.add(i);
        // Kick off the recursive helper with choices = n-1 and the factorial of n-1.
        return String.valueOf(solve(available, k, n-1, factOf(n-1), 0));
    }
    
    private int solve(List<Integer> available, int k, int choices, int contri, int ans){
        // Base case: when no more choices are left, append the last remaining digit and return.
        if(choices==0) return ans*10 + available.get(0); 
        // Determine the index of the digit using k divided by the factorial contribution of each block.
        int digit = available.remove(k/contri);
        // Recurse with the updated k (remainder), decremented choices, updated contribution, and built answer.
        return solve(available, k%contri, choices-1, contri/choices, ans*10 + digit);
    }
    
    // Helper method to compute the factorial of a given number.
    private int factOf(int n){return n==1 ? 1 : n*factOf(n-1);}
}
```

## Interview Tips
- Clarify constraints immediately; $n$ is typically small ($1 \le n \le 9$) because factorials grow extremely fast.
- Mention why a brute-force backtracking approach generating all permutations is inefficient ($O(n!)$) and justify why the mathematical factorial number system approach is optimal.
- Be prepared to write either the recursive or the iterative version cleanly.

## Revision Checklist
- [ ] Convert $k$ to 0-indexed.
- [ ] Initialize the available numbers list.
- [ ] Compute $(n-1)!$ as the starting contribution block size.
- [ ] Use integer division to pick the correct digit index.
- [ ] Use modulo to update $k$ for the next iteration.
- [ ] Handle base cases properly when $n=1$.

## Similar Problems
- Next Permutation
- Permutations
- Permutations II
- Factor Combinations

## Tags
`Math` `Recursion` `Combinatorics` `Array`
