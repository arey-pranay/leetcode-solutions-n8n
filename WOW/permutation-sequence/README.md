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
Find the $k$-th permutation sequence of numbers from $1$ to $n$ without generating all permutations.
Generate the sequence digit by digit using factorial number system and index skipping.

## Intuition
The "aha moment" is realizing that we don't need to generate permutations lexicographically one by one. Since all permutations starting with the same first digit are grouped together and their count is fixed at $(n-1)!$, we can directly determine the first digit of the $k$-th permutation by calculating $k / (n-1)!$. We then update $k$ using $k \pmod{(n-1)!}$ and repeat this process for the remaining digits.

## Algorithm
1. Convert $k$ to $0$-indexed by decrementing it by $1$.
2. Precompute or initialize a list of available numbers from $1$ to $n$.
3. Compute the factorial of $n-1$, which represents the number of permutations starting with any fixed digit.
4. Loop through each position from $n-1$ down to $1$ (or use recursion):
   - Find the index of the next digit using `k / contribution`.
   - Remove this digit from the available numbers list and append it to the result.
   - Update $k$ to the remainder: `k % contribution`.
   - Update the contribution for the next step by dividing it by the remaining choices count.
5. Append the final remaining single digit to complete the sequence and return the result as a string.

## Concept to Remember
- Factorial Number System: Expressing a number in a mixed radix base where positions correspond to factorials.
- Combinatorics: Grouping permutations by fixed prefixes to skip redundant computations.
- In-place List Manipulation: Efficiently removing elements from a dynamic list to track available choices.

## Common Mistakes
- Failing to convert $k$ to $0$-indexed, leading to off-by-one errors in index calculation.
- Integer overflow issues if $n$ is large (though standard constraints for this problem keep $n \le 9$).
- Incorrectly updating the contribution factor or choice counts during the iterative/recursive steps.
- Constructing the final result numerically instead of managing characters/strings, which risks integer overflow for larger $n$.

## Complexity Analysis
- Time: $O(n^2)$ - We iterate $n$ times, and inside the loop, removing an element from the ArrayList takes $O(n)$ time.
- Space: $O(n)$ - To store the list of available numbers from $1$ to $n$ and the recursion stack (or iterative variables).

## Commented Code
```java
class Solution {
    public String getPermutation(int n, int k) {
        // Handle edge case where n is 1 and k is 1 directly
        if(--k==0 && n==1) return "1";
        // Create a list to keep track of available numbers that can be chosen
        List<Integer> available = new ArrayList<>();
        // Populate the list with numbers from 1 to n in ascending order
        for(int i=1;i<=n;i++) available.add(i);
        // Start the recursive process with n-1 choices and the factorial of n-1 as contribution
        return String.valueOf(solve(available, k, n-1, factOf(n-1), 0));
    }
    private int solve(List<Integer> available, int k, int choices, int contri, int ans){
        // Base case: when no more choices are left, append the last remaining element
        if(choices==0) return ans*10 + available.get(0); 
        // Determine the specific digit index using integer division with the contribution size
        int digit = available.remove(k/contri);
        // Recurse for the next position with updated remainder k, decremented choices, and reduced contribution
        return solve(available, k%contri, choices-1, contri/choices, ans*10 + digit);
    }
    // Helper method to compute factorial recursively
    private int factOf(int n){return n==1 ? 1 : n*factOf(n-1);}
}
```

## Interview Tips
- Clarify constraints upfront: Mention that $n$ is typically small ($1 \le n \le 9$) because the number of permutations grows factorially.
- Discuss alternative approaches: Explain why a naive backtracking approach generating all permutations would be too slow ($O(n!)$ time).
- Write clean helper logic: Clearly explain the math behind the index calculation (`k / contri`) and remainder updates (`k % contri`).

## Revision Checklist
- [ ] Convert $k$ to $0$-indexed
- [ ] Understand why contribution equals $(n-1)!$
- [ ] Correctly update $k$ via modulo operation
- [ ] Handle list removal and shift efficiently
- [ ] Know both recursive and iterative implementations

## Similar Problems
- Next Permutation
- Permutations
- Permutations II
- Factorial Combinations

## Tags
`Array` `Math` `Recursion` `Combinatorics`
