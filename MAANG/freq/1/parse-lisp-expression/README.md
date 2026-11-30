# Parse Lisp Expression

**Difficulty:** Hard  
**Language:** Javascript  
**Tags:** `Hash Table` `String` `Stack` `Recursion`  
**Time:** O(N)  
**Space:** O(N)

---

## Solution (javascript)

```javascript
class Solution {
    int i = 0;
    int n ;
    public int evaluate(String s) {
        n = s.length();
        // (let x 2 (mult x (let x 3 y 4 (add x y))))
        // (let x 2 (mult x (let x 3 y 4 (add 3 4))
        // (let x 2 (mult x 7))
        // 14
        // x -> 2
        //     x * ()
        //         x->3 y->4
        //                 x+y
        //                 7
        //     x*7
        // 14
        // let ka last term solve krna hai
        return solve(s, new HashMap<>());
    }
    public int solve(String s, HashMap<String, Integer>  parent){
        while(s.charAt(i) == ' ') i++;
        if(s.charAt(i)!='('){
            int start=i;
            while(i<n && s.charAt(i) != ' ' && s.charAt(i) != ')') i++;
            String t = s.substring(start,i);
            return Character.isLetter(t.charAt(0)) ? parent.get(t) : Integer.parseInt(t);
        }          
        i++;
        String op="";
        while(s.charAt(i) != ' ') op += s.charAt(i++);
        i++;
        
        if(op.equals("add") || op.equals("mult")){
            int a = solve(s,parent);
            int b = solve(s,parent);
            i++;
            return op.equals("add") ? a+b : a*b;
        }
        
        HashMap<String, Integer> inner = new HashMap<>(parent);
        while(true){
            while(s.charAt(i)==' ') i++;
            if(s.charAt(i)=='(') {int ans = solve(s,inner); i++; return ans;}
            int start = i;
            while(s.charAt(i) != ' ' && s.charAt(i) != ')') i++;
            String key = s.substring(start,i); 
            if(s.charAt(i)==')'){ 
                i++; 
                return Character.isLetter(key.charAt(0)) ? inner.get(key) : Integer.parseInt(key);
            }
            inner.put(key, solve(s,inner));
        }
    }
}
```

---

---
## Quick Revision
Evaluate nested Lisp expressions with support for integer arithmetic (`add`, `mult`) and lexical variable scoping (`let`).
Recursively parse tokens by maintaining a nested scope hash map and parsing expressions via a pointer tracker.

## Intuition
The "aha moment" is recognizing that Lisp expressions are naturally hierarchical and can be evaluated recursively using a top-down parser. Because `let` expressions introduce new variable bindings that shadow outer scopes, we can pass a chain of hash maps (or new map instances copying the parent) down the recursive stack to maintain variable scoping rules. The global string pointer `i` advances as we consume tokens, mirroring an AST traversal without explicitly constructing the tree.

## Algorithm
1. Initialize a class-level pointer `i = 0` and string length `n`.
2. Kick off evaluation by calling `solve` with the expression string and a root empty scope map.
3. In `solve`, skip any leading whitespace.
4. If the current character is not `(`, parse the token until a space or `)` is reached. If it is a variable, look up its value in the current scope map; otherwise, parse it as an integer.
5. If the current character is `(`, consume it and read the operation token (`add`, `mult`, or `let`).
6. If the operation is `add` or `mult`, recursively evaluate two operands, consume the closing parenthesis, and return the computed sum or product.
7. If the operation is `let`, create a new inner scope map copying the parent scope. In a loop, parse alternating key-value pairs. If the value expression is immediately followed by a closing parenthesis, evaluate the final expression and return.
8. Update the inner scope with each evaluated variable-value pair and continue until the final expression of the `let` block is evaluated.

## Concept to Remember
- **Lexical Scoping:** Variables defined in inner blocks can shadow outer blocks, requiring scoped environments (hash maps).
- **Recursive Descent Parsing:** Structuring parsers to mirror the grammar of expressions using mutual or direct recursion.
- **Stateful Traversal:** Using a mutating index pointer to traverse a string stream without slicing the underlying string repeatedly.

## Common Mistakes
- Forgetting to create a new scope for `let` expressions, which causes variable pollution in outer scopes.
- Incorrectly handling pointer increments after parsing nested expressions or closing parentheses.
- Failing to check whether a token is a variable name (starts with a letter) or a literal integer.
- Not skipping whitespace thoroughly between arguments inside expressions.

## Complexity Analysis
- Time: O(N) - We traverse the string of length N character by character, visiting each character a constant number of times during tokenization and parsing.
- Space: O(N) - The recursion call stack and nested scope hash maps can grow up to proportional to the depth and number of variables in the expression, bounded by the input size N.

## Commented Code
```java
class Solution {
    int i = 0; // Pointer to track the current position in the string
    int n; // Total length of the input string
    
    public int evaluate(String s) {
        n = s.length(); // Initialize the string length
        // Start recursive evaluation with an empty parent scope
        return solve(s, new HashMap<>());
    }
    
    public int solve(String s, HashMap<String, Integer> parent){
        while(s.charAt(i) == ' ') i++; // Skip any leading spaces
        
        // If it's not an opening parenthesis, it's either a variable or an integer literal
        if(s.charAt(i) != '('){
            int start = i;
            // Read until the next space or closing parenthesis
            while(i < n && s.charAt(i) != ' ' && s.charAt(i) != ')') i++;
            String t = s.substring(start, i); // Extract the token string
            // If it's a letter, fetch from scope; otherwise parse integer
            return Character.isLetter(t.charAt(0)) ? parent.get(t) : Integer.parseInt(t);
        }          
        
        i++; // Consume the opening parenthesis '('
        String op = "";
        // Read the operation name (add, mult, or let)
        while(s.charAt(i) != ' ') op += s.charAt(i++);
        i++; // Consume the space after the operation
        
        // Handle arithmetic operations: add and mult
        if(op.equals("add") || op.equals("mult")){
            int a = solve(s, parent); // Evaluate first operand
            int b = solve(s, parent); // Evaluate second operand
            i++; // Consume closing parenthesis ')'
            return op.equals("add") ? a + b : a * b; // Return computed result
        }
        
        // Handle let expressions by creating a new scoped hash map
        HashMap<String, Integer> inner = new HashMap<>(parent);
        while(true){
            while(s.charAt(i) == ' ') i++; // Skip spaces
            // If the next token is a nested expression, evaluate it with inner scope and return
            if(s.charAt(i) == '(') { int ans = solve(s, inner); i++; return ans; }
            
            int start = i;
            // Read the variable name (key)
            while(s.charAt(i) != ' ' && s.charAt(i) != ')') i++;
            String key = s.substring(start, i); 
            
            // If we hit a closing parenthesis, the key is actually the final return expression of let
            if(s.charAt(i) == ')'){ 
                i++; // Consume ')'
                return Character.isLetter(key.charAt(0)) ? inner.get(key) : Integer.parseInt(key);
            }
            
            // Otherwise, evaluate the expression for the variable value and store it in inner scope
            inner.put(key, solve(s, inner));
        }
    }
}
```

## Interview Tips
- Clarify the grammar and supported operations upfront before writing code.
- Explain how variable scoping is handled so the interviewer knows you understand lexical binding.
- Dry run a simple `let` expression with nested variables to demonstrate your pointer tracking logic.
- Keep your helper methods clean; separating scope handling from expression parsing makes the code easier to reason about.

## Revision Checklist
- [ ] Understand how to parse tokens using a mutating index pointer.
- [ ] Handle lexical scoping correctly by copying parent maps for inner blocks.
- [ ] Differentiate between variable lookups and integer literal parsing.
- [ ] Manage correct consumption of opening and closing parentheses.
- [ ] Analyze time and space complexity based on string length and recursion depth.

## Similar Problems
- `Valid Number`
- `Basic Calculator`
- `Basic Calculator III`
- `Mini Parser`

## Tags
`Hash Table` `String` `Stack` `Recursion`
