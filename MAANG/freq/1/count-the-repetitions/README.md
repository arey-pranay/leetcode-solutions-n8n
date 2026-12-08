# Count The Repetitions

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Two Pointers` `String` `Dynamic Programming`  
**Time:** O(n1 + n2)  
**Space:** O(n2)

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
Count the maximum number of repetitions of a substring `s2` within `n2` occurrences in another string `s1`.
This problem can be solved by finding the length of the substring `s2` and using it to calculate the maximum number of repetitions.

## Intuition
The key insight here is that the maximum number of repetitions of `s2` within `s1` is equivalent to the number of times `s2` can fit into `s1` without exceeding `n2` occurrences. We can calculate this by finding the length of `s2` and dividing the length of `s1` by this length.

## Algorithm
1. Convert `s2` to a Set of characters to remove duplicates.
2. Filter out non-matching characters from `s1` to create a new string `s1Filtered`.
3. Calculate the length of `s1Filtered` and `s2`.
4. Use the length of `s2` to calculate the maximum number of repetitions by dividing the length of `s1Filtered` by the length of `s2` and multiplying by `n2`.

## Concept to Remember
* Strings can be filtered by removing non-matching characters.
* The length of a string can be used to calculate the maximum number of repetitions.
* Using a Set to remove duplicates can improve efficiency.

## Common Mistakes
* Failing to remove duplicates from `s2` can lead to incorrect results.
* Not filtering out non-matching characters from `s1` can lead to incorrect results.
* Not considering the case where `s2` is empty.

## Complexity Analysis
- Time: O(n1 + n2) - reason: filtering characters from `s1` and converting `s2` to a Set.
- Space: O(n2) - reason: storing `s2` in a Set.

## Commented Code
```java
class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {
        // Convert s2 to a Set of characters to remove duplicates.
        Set<Character> charS2 = new HashSet<>();
        for (char c : s2.toCharArray()) charS2.add(c);
        
        // Filter out non-matching characters from s1.
        StringBuilder s1Filtered = new StringBuilder("");
        for (char c : s1.toCharArray()) if (charS2.contains(c)) s1Filtered.append(c);
        
        // Calculate the length of s1Filtered and s2.
        int s1FilteredLength = s1Filtered.length();
        int s2Length = s2.length();
        
        // Calculate the maximum number of repetitions.
        return func(s1Filtered.toString(), s2, 0, n1) / n2;
    }

    private int func(String s1, String s2, int j, int rem) {
        // Base case: if rem is 0 or j exceeds the length of s2, return 0.
        if (rem == 0 || j > s2.length()) return 0;
        
        int count = 0;
        char[] a = s1.toCharArray();
        
        // Iterate over the characters in s1.
        while (rem-- > 0) {
            for (char c : a) {
                // If the character matches the current character in s2, increment j.
                if (c == s2.charAt(j)) j++;
                // If j reaches the length of s2, increment the count and reset j.
                if (j == s2.length()) {
                    count++; j = 0;
                }
            }
        }
        
        // Return the count of repetitions.
        return count;
    }
}
```

## Interview Tips
* Make sure to filter out non-matching characters from `s1` to get accurate results.
* Use a Set to remove duplicates from `s2` for efficiency.
* Consider the case where `s2` is empty.
* Make sure to handle edge cases, such as `n2` being 0.

## Revision Checklist
- [ ] Review the concept of filtering strings.
- [ ] Understand how to use a Set to remove duplicates.
- [ ] Practice solving problems that involve string manipulation.
- [ ] Review the concept of complexity analysis.

## Similar Problems
* [LeetCode 443.](https://leetcode.com/problems/maximum-galaxy-size/)
* [LeetCode 468.](https://leetcode.com/problems/validation-of-a-published-article/)
* [LeetCode 525.](https://leetcode.com/problems/contiguous-array/)

## Tags
`Array` `Hash Map` `String` `Manipulation` `Algorithmic`
