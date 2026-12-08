# Count The Repetitions

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Two Pointers` `String` `Dynamic Programming`  
**Time:** See complexity section  
**Space:** See complexity section

---

## Solution (java)

```java
class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        Set<Character> charS2 = new HashSet<>();
        for(char c : s2.toCharArray()) charS2.add(c);
        StringBuilder s1Filtered= new StringBuilder("");
        for(char c : s1.toCharArray()) if(charS2.contains(c)) s1Filtered.append(c);
        // s2 jitni baar aaya, usko n2 se divide krdege
        // System.out.println(s1Filtered.toString() + " " +s2);
        return func(s1Filtered.toString(),s2,0,n1)/n2;
        // abcd
        // cda
        // (n1/n2)*jitni baar s2 s1 me milra hai
    }
    private int func(String s1, String s2, int j, int rem){
        if(rem==0 || j>s2.length()) return 0;
        int count = 0;
        char[] a = s1.toCharArray(); 
        while(rem-- > 0){
            for(char c : a){
                if(c==s2.charAt(j)) j++;
                if(j==s2.length()){
                    count++; j=0;
                }
            }
        }
        //s2 jahan tk match hua wahan tk theek, since s1 khtm hogya to ab s2 ko wahi se resume krege, and s2 khtm hua to count increment hojayega bs.
        return count;
    }
}
// str1 = abababab
// str2 = abab

```

---

---
## Quick Revision
Given two strings $s1, s2$ and integers $n1, n2$, find the maximum integer $M$ such that $(s2 \times M)$ can be obtained from $(s1 \times n1)$.
Solve it by filtering $s1$ to keep only characters present in $s2$, then tracking the state (matching index of $s2$ and remaining count of $s1$) to detect repeating cycles and skip redundant computations.

## Intuition
The "aha moment" is realizing that since $n1$ can be extremely large (up to $10^6$), simulating the string repetition character-by-character will result in a Time Limit Exceeded (TLE) error. However, the state is defined only by the current index in $s2$ (from $0$ to $|s2|-1$) and the number of processed blocks of $s1$. By the Pigeonhole Principle, after at most $|s2| + 1$ iterations of scanning $s1$, we must encounter a repeating state (the same index in $s2$). Once a cycle is detected, we can mathematically jump forward over millions of $s1$ blocks in $O(1)$ time rather than looping through them.

## Algorithm
1. Extract and store all unique characters present in $s2$ into a set to filter out irrelevant characters from $s1$, forming a condensed version of $s1$.
2. Initialize state tracking arrays or a hash map to record the match count of $s2$ and the index of $s2$ reached at the end of each $s1$ block.
3. Iterate through $n1$ blocks of the filtered $s1$, matching characters sequentially against $s2$.
4. Check if the current $s2$ index has been seen before in a previous $s1$ block.
5. If a cycle is detected, calculate the number of full cycles that fit into the remaining $n1$ blocks and extrapolate the total count of $s2$ matches instantly.
6. Simulate the remaining fractional part block-by-block and return the total count of $s2$ divided by $n2$.

## Concept to Remember
- Pigeonhole Principle for cycle detection in state transitions.
- String matching and pattern repetition optimization.
- Mathematical extrapolation to
