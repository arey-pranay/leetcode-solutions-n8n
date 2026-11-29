# Number Of Atoms

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Hash Table` `String` `Stack` `Sorting`  
**Time:** O(N log K)  
**Space:** O(N)

---

## Solution (java)

```java
class Solution {
    int i = 0; // tracks current position
    String f;
    int n;
    public String countOfAtoms(String formula) {
        f = formula; n = f.length();
        TreeMap<String, Integer> tm = parse();
        StringBuilder sb = new StringBuilder("");
        for(Map.Entry<String, Integer> e : tm.entrySet()) {
            sb.append(e.getKey());
            if (e.getValue() > 1)
                sb.append(e.getValue());
        }
        return sb.toString();
    }

    //current part k atoms ko tm m store krega parse
    private TreeMap<String, Integer> parse() {
        TreeMap<String, Integer> map = new TreeMap<>();
        while (i < n && f.charAt(i) != ')') {
            if (f.charAt(i) == '(') {
                i++;
                TreeMap<String, Integer> inner = parse();
                i++;
                int num = getNumber();
                for (Map.Entry<String, Integer> e : inner.entrySet()) {
                    String key = e.getKey();
                    int updatedValue = map.getOrDefault(key, 0) + e.getValue() * num;
                    map.put(key, updatedValue);
                }
            } else { // store atoms as string
                StringBuilder currEl = new StringBuilder();
                currEl.append(f.charAt(i++));
                while (i < n && Character.isLowerCase(f.charAt(i))) currEl.append(f.charAt(i++));
                int num = getNumber();
                String atom = currEl.toString();
                map.put(atom, map.getOrDefault(atom, 0) + num);
            }
        }
        return map;
    }
    private int getNumber() { // keep accumulating and moving till the next character is not a number
        int num = 0;
        while (i < n && Character.isDigit(f.charAt(i))) {
            num *= 10;
            num += (f.charAt(i) - '0');
            i++;
        }
        return num == 0 ? 1 : num;
    }
    // H -> 1 // O -> 2
}
```

---

---
## Quick Revision
Given a chemical formula string, return the count of each atom in sorted order.
Solve it recursively or using a stack to parse nested parentheses, multiplying counts by subsequent multipliers.

## Intuition
Chemical formulas exhibit a hierarchical, nested structure similar to grammar or arithmetic expressions with parentheses. This immediately suggests a recursive descent parsing approach or stack-based evaluation. When we encounter an opening parenthesis '(', we can recursively parse the inner chemical expression. Once the closing parenthesis ')' is found, we extract the multiplier following it and scale all atom counts inside the inner scope before merging them back into the parent scope. Using a sorted map (like TreeMap) ensures that elements are naturally ordered alphabetically upon final output generation.

## Algorithm
1. Initialize a global pointer `i` at index 0 and store the length of the formula string `n`.
2. Define a recursive helper function `parse()` that maintains a local map for atom counts.
3. While `i < n` and the current character is not `')'`:
   - If the character is `'('`, increment `i`, recursively call `parse()` to get the inner map, increment `i` past the `')'`, and extract any trailing multiplier via `getNumber()`. Multiply all inner atom counts by this multiplier and merge them into the current map.
   - If the character is an uppercase letter, parse the full element name (one uppercase followed by optional lowercase letters), extract any trailing multiplier via `getNumber()`, and add it to the current map.
4. If the character is `')'`, return the current map to the caller.
5. In the main function, take the top-level returned `TreeMap`, iterate through its entries in sorted order, and format them into the final result string (omitting counts of 1).

## Concept to Remember
- **Recursive Descent Parsing:** Breaking down nested structures by matching sub-problems to recursive function calls.
- **State Management:** Tracking indices across recursive calls without passing them explicitly by using class-level pointers.
- **Hierarchical Aggregation:** Propagating scalar multipliers down through nested scopes and merging results upstream.

## Common Mistakes
- Forgetting that an atom without an explicit trailing number implicitly has a count of 1.
- Not advancing the pointer past the closing parenthesis `')'` after parsing an inner expression.
- Failing to handle multi-character lowercase element names correctly (e.g., "Mg" vs "M" and "g").
- Not using a sorted data structure, leading to incorrectly ordered chemical element outputs.

## Complexity Analysis
- Time: O(N log K) - where N is the length of the formula and K is the number of unique atoms. Each character is processed a constant number of times, and map insertions take logarithmic time relative to the number of unique keys.
- Space: O(N) - due to the recursion stack depth and the storage required for maps holding unique atoms in worst-case nested scenarios.

## Commented Code
```java
class Solution {
    int i = 0; // Tracks the current parsing position in the formula string
    String f; // Stores the input formula string
    int n; // Stores the total length of the formula string
    
    public String countOfAtoms(String formula) {
        f = formula; n = f.length(); // Initialize class fields
        TreeMap<String, Integer> tm = parse(); // Parse the formula starting from index 0
        StringBuilder sb = new StringBuilder(""); // Build the final result string
        
        // Iterate through the sorted TreeMap to construct the output
        for(Map.Entry<String, Integer> e : tm.entrySet()) {
            sb.append(e.getKey()); // Append the atom name
            if (e.getValue() > 1) // Append count only if greater than 1
                sb.append(e.getValue());
        }
        return sb.toString(); // Return the formatted chemical count string
    }

    // Parses atoms and nested parentheses, returning a map of atom counts for the current scope
    private TreeMap<String, Integer> parse() {
        TreeMap<String, Integer> map = new TreeMap<>(); // Map to store atom counts for this scope
        while (i < n && f.charAt(i) != ')') { // Process until end of string or closing parenthesis
            if (f.charAt(i) == '(') { // Handle nested expression
                i++; // Skip past '('
                TreeMap<String, Integer> inner = parse(); // Recursively parse inner expression
                i++; // Skip past ')'
                int num = getNumber(); // Extract the multiplier following the closing parenthesis
                for (Map.Entry<String, Integer> e : inner.entrySet()) {
                    String key = e.getKey();
                    // Scale inner atom counts by the multiplier and add to current map
                    int updatedValue = map.getOrDefault(key, 0) + e.getValue() * num;
                    map.put(key, updatedValue);
                }
            } else { // Handle regular element name
                StringBuilder currEl = new StringBuilder();
                currEl.append(f.charAt(i++)); // Append the mandatory uppercase letter
                // Append any trailing lowercase letters belonging to the same element
                while (i < n && Character.isLowerCase(f.charAt(i))) currEl.append(f.charAt(i++));
                int num = getNumber(); // Extract the element's count
                String atom = currEl.toString();
                // Add atom count to the map
                map.put(atom, map.getOrDefault(atom, 0) + num);
            }
        }
        return map; // Return the accumulated atom map for this scope
    }
    
    // Helper to parse numbers following elements or parentheses
    private int getNumber() { 
        int num = 0;
        // Keep accumulating digits to form the complete integer
        while (i < n && Character.isDigit(f.charAt(i))) {
            num *= 10;
            num += (f.charAt(i) - '0');
            i++;
        }
        // If no number is specified, default multiplier is 1
        return num == 0 ? 1 : num;
    }
}
```

## Interview Tips
- Clarify whether the input formula is guaranteed to be valid. If validation is needed, mention how you would add error-handling checks.
- Discuss alternative approaches, such as using an explicit `Stack` of HashMaps instead of recursion, which avoids recursion depth limits in very deeply nested formulas.
- Explain clearly why a `TreeMap` is chosen over a `HashMap` (to automatically maintain alphabetical sorting of chemical elements).

## Revision Checklist
- [ ] Understand how recursion handles nested parentheses scopes.
- [ ] Know how to parse element names with mixed upper and lower case letters.
- [ ] Correctly handle default multipliers (implicit value of 1).
- [ ] Remember to use a sorted collection for output ordering.

## Similar Problems
- `Decode String`
- `Valid Number`
- `Basic Calculator`

## Tags
`Hash Table` `String` `Stack` `Recursion` `Sorting`
