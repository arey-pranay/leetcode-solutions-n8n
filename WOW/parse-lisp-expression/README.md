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
Evaluate nested Lisp expressions containing `add`, `mult`, and `let` operations with variable scoping.
Recursively parse tokens using a lexical scanner and maintain symbol tables using a parent-child scope chain.

## Intuition
The "aha moment" in parsing nested expressions is recognizing that expressions form a tree structure mirroring recursive function calls. 
By utilizing a shared or inherited scope dictionary (`HashMap`), variables declared in a `let` block are automatically visible to subsequent expressions within that block, while shadowing any outer variables without mutating parent scopes permanently.

## Algorithm
1. Initialize a global pointer `i` to track the current parsing index in the string `s`, and `n` as the length of the string.
2. Call the main `solve` function passing a new, empty parent scope hash map.
3. In `solve`, skip any leading whitespace characters.
4. If the current character is not `(`, it's either an integer literal or a variable name; extract it, evaluate it against the current scope if it is a variable, and return its integer value.
5. If the current character is `(`, consume it and read the operation token (`add`, `mult`, or `let`).
6. If the operation is `add` or `mult`, recursively evaluate the two argument sub-expressions, consume the closing parenthesis, and return their sum or product.
7. If the operation is `let`, create a new scope map initialized with copies of the parent scope. Loop to parse alternating key-value pairs; for each key, evaluate its value expression within the updated inner scope and store it.
8. When the final expression of the `let` block is reached, evaluate and return its result, ensuring the pointer skips past the closing parenthesis.

## Concept to Remember
- **Lexical Scoping:** Variables have local visibility rules where inner scopes can shadow outer ones.
- **Recursive Descent Parsing:** Grammars with nested parentheses map naturally to recursive functions.
- **Scope Inheritance:** Passing maps by value or constructing new scopes with parent references prevents scope pollution.

## Common Mistakes
- Failing to correctly skip whitespace characters between tokens.
- Mutating the parent scope directly during a `let` expression instead of creating a local child scope.
- Incorrectly handling pointer increments after encountering closing parentheses `)`.
- Forgetting that variables can evaluate to negative numbers or multi-digit integers.

## Complexity Analysis
- Time: O(N) - Every character in the string is visited and processed a constant number of times during the recursive parse.
- Space: O(N) - The call stack depth and scope hash maps can grow proportionally to the length and nesting depth of the expression string.

## Commented Code
```java
class Solution {
    int i = 0; // Pointer tracking the current character index in the string
    int n; // Total length of the input expression string
    
    public int evaluate(String s) {
        n = s.length(); // Initialize string length
        // Start the recursive evaluation with an empty root scope
        return solve(s, new HashMap<>());
    }
    
    public int solve(String s, HashMap<String, Integer> parent){
        while(s.charAt(i) == ' ') i++; // Skip any whitespace before the next token
        
        // If it does not start with '(', it is a variable name or integer literal
        if(s.charAt(i) != '('){
            int start = i; // Mark the start of the token
            // Advance pointer until we hit a space or closing parenthesis
            while(i < n && s.charAt(i) != ' ' && s.charAt(i) != ')') i++;
            String t = s.substring(start, i); // Extract the token string
            // If it's a letter, look it up in scope; otherwise, parse it as an integer
            return Character.isLetter(t.charAt(0)) ? parent.get(t) : Integer.parseInt(t);
        }          
        
        i++; // Skip the opening parenthesis '('
        String op = ""; // Variable to store the operation name
        // Read characters until space to extract the operator ('add', 'mult', or 'let')
        while(s.charAt(i) != ' ') op += s.charAt(i++);
        i++; // Skip the space after the operator
        
        // Handle 'add' and 'mult' operations
        if(op.equals("add") || op.equals("mult")){
            int a = solve(s, parent); // Evaluate the first operand recursively
            int b = solve(s, parent); // Evaluate the second operand recursively
            i++; // Skip the closing parenthesis ')' of this expression
            return op.equals("add") ? a + b : a * b; // Return computed sum or product
        }
        
        // Handle 'let' expressions by creating a new inner scope inheriting from parent
        HashMap<String, Integer> inner = new HashMap<>(parent);
        while(true){
            while(s.charAt(i) == ' ') i++; // Skip whitespace
            // If the next token is an expression starting with '(', evaluate it as the final body
            if(s.charAt(i) == '(') { 
                int ans = solve(s, inner); 
                i++; 
                return ans; 
            }
            int start = i; // Mark start of key or final expression variable/literal
            // Advance pointer to end of token
            while(s.charAt(i) != ' ' && s.charAt(i) != ')') i++;
            String key = s.substring(start, i); // Extract the key or final return value
            
            // If we hit a closing parenthesis, this token is the final return expression of the let block
            if(s.charAt(i) == ')'){ 
                i++; // Skip closing parenthesis
                return Character.isLetter(key.charAt(0)) ? inner.get(key) : Integer.parseInt(key);
            }
            
            // Otherwise, it's a variable assignment: evaluate its expression and store in inner scope
            inner.put(key, solve(s, inner));
        }
    }
}
```

## Interview Tips
- Clarify the grammar and inputs upfront: confirm all operations are valid and parentheses are balanced.
- Discuss how scoping is handled; interviewers love to hear about immutable maps or scope chaining versus local map cloning.
- Walk through a small example (like `(let x 2 (add x 3))`) step-by-step using your pointer and scope state to prove correctness.

## Revision Checklist
- [ ] Understand how recursive descent parsing applies to prefix notation expressions.
- [ ] Implement robust token extraction handling spaces and parentheses.
- [ ] Correctly manage variable scoping and shadowing in `let` expressions.
- [ ] Trace time and space complexity based on string length and nesting depth.

## Similar Problems
- `Basic Calculator`
- `Basic Calculator III`
- `Implement Trie (Prefix Tree)`
- `Decode String`

## Tags
`Hash Map` `String` `Stack` `Recursion`
