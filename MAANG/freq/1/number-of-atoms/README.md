# Number Of Atoms

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Hash Table` `String` `Stack` `Sorting`  
**Time:** O(N^2 log K)  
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
Solve this using recursive descent parsing with a global index and a TreeMap to accumulate atom frequencies.

## Intuition
The chemical formula has a nested structure similar to arithmetic expressions with parentheses, where sub-expressions are multiplied by a trailing number. The "aha moment" is realizing that we can use recursion to naturally process nested parentheses. When we encounter an opening parenthesis, we recursively parse the inner atoms, multiply their counts by any subsequent multiplier, and merge them into the current level's map.

## Algorithm
1. Initialize a global pointer `i` to 0 and store the formula length `n`.
2. Call the recursive helper function `parse()` which returns a `TreeMap` of atom frequencies.
3. Inside `parse()`, initialize an empty `TreeMap` to store atom counts for the current scope.
4. Loop while pointer `i` is within bounds and the character is not `)`:
   - If the character is `(`, increment `i`, recursively call `parse()` to get the inner map, increment `i` past `)`, and parse the trailing multiplier number. Multiply all inner atom counts by this number and merge them into the current map.
   - If the character is an uppercase letter, parse the full element name (uppercase followed by any lowercase letters), parse the trailing count (defaulting to 1 if absent), and add it to the current map.
5. Return the accumulated `TreeMap` from `parse()`.
6. In the main method, iterate through the sorted `TreeMap` entries and format them into the final result string, omitting the count if it is 1.

## Concept to Remember
- **Recursive Descent Parsing:** Breaking down hierarchical, nested structures by matching grammar rules via recursive function calls.
- **State Management:** Using a mutable global pointer (`i`) to track parsing progress across stack frames.
- **Ordered Maps:** Utilizing `TreeMap` to automatically maintain lexicographical sorting of keys (atom names).

## Common Mistakes
- Forgetting to advance the pointer past the closing parenthesis `)` after a recursive call.
- Not handling atom names with lowercase letters properly (e.g., parsing "Mg" as 'M' and 'g' separately).
- Failing to default the atom count or multiplier to 1 when no number follows.
- Incorrectly merging nested maps by overwriting values instead of adding to existing counts (`getOrDefault`).

## Complexity Analysis
- Time: O(N^2 log K) - where N is the length of the formula and K is the number of unique atoms. In the worst case of deeply nested parentheses, maps are repeatedly merged, leading to quadratic behavior relative to string length, with log K factor for TreeMap insertions.
- Space: O(N) - due to the recursion stack depth and the storage required for the TreeMaps holding atom counts.

## Commented Code
```java
class Solution {
    int i = 0; // Tracks the current parsing position in the formula string
    String f; // Holds the input chemical formula string
    int n; // Stores the total length of the formula string
    
    public String countOfAtoms(String formula) {
        f = formula; n = f.length(); // Initialize class-level variables
        TreeMap<String, Integer> tm = parse(); // Parse the entire formula starting from index 0
        StringBuilder sb = new StringBuilder(""); // Initialize result builder
        
        // Iterate through the sorted TreeMap entries to construct the final string
        for(Map.Entry<String, Integer> e : tm.entrySet()) {
            sb.append(e.getKey()); // Append the atom name
            if (e.getValue() > 1) // If count is greater than 1, append the count
                sb.append(e.getValue());
        }
        return sb.toString(); // Return the formatted chemical count string
    }

    // Parses the current scope of atoms and returns their aggregated counts in a sorted map
    private TreeMap<String, Integer> parse() {
        TreeMap<String, Integer> map = new TreeMap<>(); // Map to store atom counts for this scope
        while (i < n && f.charAt(i) != ')') { // Process until end of string or closing parenthesis
            if (f.charAt(i) == '(') { // If nested parentheses are found
                i++; // Skip the opening '('
                TreeMap<String, Integer> inner = parse(); // Recursively parse the inner expression
                i++; // Skip the closing ')'
                int num = getNumber(); // Parse the multiplier following the closing parenthesis
                // Multiply inner atom counts by the multiplier and merge into current map
                for (Map.Entry<String, Integer> e : inner.entrySet()) {
                    String key = e.getKey();
                    int updatedValue = map.getOrDefault(key, 0) + e.getValue() * num;
                    map.put(key, updatedValue);
                }
            } else { // Process a regular chemical element
                StringBuilder currEl = new StringBuilder();
                currEl.append(f.charAt(i++)); // Append the mandatory uppercase first letter
                // Append any subsequent lowercase letters belonging to the element name
                while (i < n && Character.isLowerCase(f.charAt(i))) currEl.append(f.charAt(i++));
                int num = getNumber(); // Parse the element's count
                String atom = currEl.toString();
                // Add or update the atom count in the map
                map.put(atom, map.getOrDefault(atom, 0) + num);
            }
        }
        return map; // Return the map for the current scope
    }
    
    // Parses consecutive digits to extract a number; returns 1 if no digits are present
    private int getNumber() { 
        int num = 0;
        while (i < n && Character.isDigit(f.charAt(i))) {
            num *= 10; // Shift previous digits left
            num += (f.charAt(i) - '0'); // Convert char to int and add
            i++; // Advance pointer
        }
        return num == 0 ? 1 : num; // Default to 1 if no number was found
    }
}
```

## Interview Tips
- Clarify grammar rules upfront: Can there be nested parentheses? Are element names always one uppercase letter followed by optional lowercase letters?
- Discuss alternative approaches, such as using an explicit Stack of HashMaps instead of recursion to avoid call stack overflow on deeply nested inputs.
- Walk through a small trace (like `K4(ON(SO3)2)2`) during the explanation to demonstrate how the pointer and multipliers work.

## Revision Checklist
- [ ] Understand recursive descent parsing mechanics.
- [ ] Handle element names with single uppercase or uppercase + lowercase letters.
- [ ] Properly parse optional trailing numbers for elements and parentheses.
- [ ] Merge nested map entries correctly using `getOrDefault`.
- [ ] Ensure output keys are sorted lexicographically.

## Similar Problems
- Decode String
- Valid Number
- Basic Calculator
- Parse Lisp Expression

## Tags
`Hash Table` `String` `Stack` `Recursion` `Sorting`
