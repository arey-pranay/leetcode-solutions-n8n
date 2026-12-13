# Replace All Digits With Characters

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `String`  
**Time:** O(N)  
**Space:** O(N)

---

## Solution (java)

```java
class Solution {
    public String replaceDigits(String s) {
        char[] carr = s.toCharArray();
        for(int i=1;i<s.length();i+=2){;
            carr[i] = shift(s.charAt(i-1),(int)(s.charAt(i))-'0');
        }
        return new String(carr);
    }
    private char shift(char c, int val){
        return (char) (c+val);
    }
}
```

---

---
## Quick Revision
The problem requires replacing every digit in a string with a character that is shifted forward by the numeric value of that digit from the preceding character.
You solve it by converting the string to a character array, iterating through every odd index, and applying a helper shift function using the preceding even index character and the integer value of the current digit.

## Intuition
The "aha moment" in this problem lies in recognizing that digits only ever appear at odd indices (1, 3, 5, etc.) while letters appear exclusively at even indices (0, 2, 4, etc.). Because strings in Java are immutable, the most efficient approach is to convert the string into a mutable character array. We can then step through the array with a loop incrementing by 2, directly transforming each digit in-place by adding its integer value to the ASCII value of the character immediately preceding it.

## Algorithm
1. Convert the input string `s` into a character array `carr` to allow in-place mutations.
2. Initialize a `for` loop starting at index `i = 1` and incrementing by `2` (`i += 2`) to target every digit position.
3. Inside the loop, extract the preceding character at `i - 1` and convert the current character at `i` into its integer equivalent by subtracting `'0'`.
4. Call the `shift` helper function passing the character and the integer offset, which casts `c + val` back to a `char`.
5. Assign the returned character from the `shift` function back to `carr[i]`.
6. After the loop completes, convert the modified character array `carr` back into a new `String` and return it.

## Concept to Remember
- **In-place Mutation via Character Arrays:** Strings in Java are immutable; converting them to `char[]` avoids repeated string concatenation overhead.
- **ASCII Character Arithmetic:** Characters in Java are backed by integer ASCII values, allowing direct arithmetic addition and subtraction (e.g., `(int)c - '0'`).
- **Step Iteration:** Processing array elements with steps greater than one (`i += 2`) to handle paired patterns like character-digit sequences.

## Common Mistakes
- Forgetting to convert the string to a character array and attempting to mutate the string directly, which causes compilation errors.
- Incorrectly handling the index bounds or step increments, leading to `ArrayIndexOutOfBoundsException`.
- Failing to subtract `'0'` from the digit character, accidentally using the ASCII value of the digit instead of its numeric value.
- Not casting the result of the character addition back to `char` inside the helper function.

## Complexity Analysis
- Time: O(N) - We iterate through the string of length N once, performing constant time operations at each step.
- Space: O(N) - We allocate a character array of size N to store the mutable characters before returning the final string.

## Commented Code
```java
class Solution {
    public String replaceDigits(String s) {
        // Convert the immutable string into a mutable character array
        char[] carr = s.toCharArray();
        // Loop starting at index 1 and jumping by 2 to target every digit position
        for(int i = 1; i < s.length(); i += 2){;
            // Shift the character at i-1 by the numeric value of the digit at i
            carr[i] = shift(s.charAt(i - 1), (int)(s.charAt(i)) - '0');
        }
        // Convert the modified character array back to a string and return it
        return new String(carr);
    }
    
    // Helper function to calculate the shifted character
    private char shift(char c, int val){
        // Add the integer value to the character's ASCII value and cast back to char
        return (char) (c + val);
    }
}
```

## Interview Tips
- Clarify constraints, such as whether the string length is always even or guaranteed to follow a strict `letter-digit-letter-digit` pattern.
- Mention the choice of converting to a `char[]` upfront as an optimization for string immutability in Java.
- Discuss how ASCII values work when converting character digits to integers (`c - '0'`).
- Keep helper functions clean and well-scoped to demonstrate good modular design principles.

## Revision Checklist
- [ ] Understand why we iterate with `i += 2`
- [ ] Know how to convert a char digit to an int using `'0'`
- [ ] Remember that Java strings are immutable
- [ ] Understand ASCII character shifting mechanics

## Similar Problems
- `Replace All ?'s to Avoid Consecutive Repeating Characters`
- `Goal Parser Interpretation`
- `Check if the Sentence Is Pangram`

## Tags
`String` `Simulation` `Array`
