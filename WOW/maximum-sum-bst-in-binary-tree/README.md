# Maximum Sum Bst In Binary Tree

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Dynamic Programming` `Tree` `Depth-First Search` `Binary Search Tree` `Binary Tree` `DP on Trees`  
**Time:** O(N)  
**Space:** O(H)

---

## Solution (java)

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    // entire right subtree kbhi root se chhota number nhi aayega na.
    class Answer{
        boolean isBST; 
        int sum;
        int min;
        int max;
        Answer(boolean isBST, int sum, int max, int min){
            this.isBST = isBST; this.sum = sum; this.max = max; this.min = min;
        }
    }
    int maxSum = Integer.MIN_VALUE;
    public int maxSumBST(TreeNode root) {
        func(root);
        return Math.max(0,maxSum);
    }
    public Answer func(TreeNode root){
        if(root==null) return new Answer(true,0,Integer.MIN_VALUE,Integer.MAX_VALUE);
        Answer ans = new Answer(false, root.val,Integer.MIN_VALUE,Integer.MAX_VALUE);
        int leftVal = root.left == null ? root.val-1 : root.left.val;
        int rightVal = root.right == null ? root.val+1: root.right.val;
        Answer leftAns = func(root.left);
        Answer rightAns = func(root.right);
        ans.min = Math.min(leftAns.min,root.val);
        ans.max = Math.max(rightAns.max,root.val);
        ans.sum += leftAns.sum + rightAns.sum;
        if(leftAns.max < root.val && rightAns.min > root.val && leftAns.isBST && rightAns.isBST) ans.isBST = true;
        if(ans.isBST) maxSum = Math.max(maxSum, ans.sum);
        return ans;
    }
   
}
```

---

---
## Quick Revision
Find the maximum sum of all keys of any sub-tree which is also a Binary Search Tree (BST).
Solve this by post-order traversing the tree and passing validation properties (min, max, isBST, sum) up from children to parents.

## Intuition
The "aha moment" comes from realizing that to validate whether a tree is a BST and calculate its sum, we need information from both subtrees. Specifically, every node needs to know the maximum value in its left subtree and the minimum value in its right subtree, alongside whether those subtrees are already valid BSTs. By performing a bottom-up (post-order) traversal, a node can combine its children's metadata in $O(1)$ time. If both children are valid BSTs and the current node respects the BST property (greater than left max and less than right min), then the current subtree is also a BST, allowing us to update our global maximum sum.

## Algorithm
1. Define a helper metadata class `Answer` to store four properties for any subtree: `isBST` (boolean), `sum` (integer), `max` (integer), and `min` (integer).
2. Maintain a global variable `maxSum` initialized to `Integer.MIN_VALUE` to track the maximum BST sum found so far.
3. Write a recursive helper function `func(TreeNode root)` that returns an `Answer` object for the subtree rooted at `root`.
4. Base Case: If `root` is null, return an `Answer` indicating it is a valid BST (`isBST = true`), with a sum of `0`, a minimum of `Integer.MAX_VALUE`, and a maximum of `Integer.MIN_VALUE`.
5. Recursively call `func` on `root.left` and `func` on `root.right` to get `leftAns` and `rightAns`.
6. Calculate the current subtree's properties:
   - `ans.min = Math.min(leftAns.min, root.val)`
   - `ans.max = Math.max(rightAns.max, root.val)`
   - `ans.sum = root.val + leftAns.sum + rightAns.sum`
7. Check if the current subtree forms a valid BST by verifying that `leftAns.isBST`, `rightAns.isBST`, `leftAns.max < root.val`, and `rightAns.min > root.val`.
8. If all conditions are met, set `ans.isBST = true` and update `maxSum = Math.max(maxSum, ans.sum)`.
9. Return the `ans` object to the parent node.
10. After the recursion completes, return `Math.max(0, maxSum)` to handle edge cases where all BST sums are negative or the tree contains only negative values (returning 0 for an empty BST).

## Concept to Remember
- **Bottom-Up Tree DP / Post-Order Traversal:** Solving sub-problems at children first and aggregating results at the parent.
- **BST Range Validation:** A binary tree node is valid if and only if its value is greater than the maximum value in its left subtree and smaller than the minimum value in its right subtree.
- **State Passing:** Encapsulating multiple return values into a custom object to avoid redundant traversals.

## Common Mistakes
- Forgetting to initialize base cases for null nodes with extreme limits (`Integer.MIN_VALUE` for max and `Integer.MAX_VALUE` for min) so boundary comparisons work correctly.
- Failing to handle negative node values correctly, which can break uninitialized or poorly bounded sum variables.
- Validating only immediate children instead of checking the overall minimum and maximum of the entire left and right subtrees.
- Forgetting to return `0` if the tree contains no valid BSTs and all sums are negative.

## Complexity Analysis
- Time: $O(N)$ - We visit each node in the binary tree exactly once during the post-order traversal, performing constant time $O(1)$ work at each node.
- Space: $O(H)$ - The recursion stack uses space proportional to the height of the tree $H$ ($O(N)$ in the worst case for a skewed tree, $O(\log N)$ for a balanced tree).

## CommentedCode
```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    // Helper class to pass multiple states up the recursion tree for each subtree.
    class Answer{
        boolean isBST; // Flag indicating if the current subtree is a valid BST
        int sum;       // Total sum of node values in the current subtree
        int min;       // Minimum value found in the current subtree
        int max;       // Maximum value found in the current subtree
        
        // Constructor to easily initialize the Answer object
        Answer(boolean isBST, int sum, int max, int min){
            this.isBST = isBST; 
            this.sum = sum; 
            this.max = max; 
            this.min = min;
        }
    }
    
    // Global variable to track the maximum BST sum encountered across all subtrees.
    int maxSum = Integer.MIN_VALUE;

    public int maxSumBST(TreeNode root) {
        // Kick off the recursive bottom-up traversal starting from the root.
        func(root);
        // Return the maximum sum found, ensuring we return at least 0 if all sums are negative.
        return Math.max(0, maxSum);
    }
    
    public Answer func(TreeNode root){
        // Base case: If node is null, it's technically a valid BST with a sum of 0.
        // Min is set to MAX_VALUE and Max is set to MIN_VALUE so parent comparisons pass successfully.
        if(root == null) return new Answer(true, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        
        // Recursively compute the answer for the left and right subtrees.
        Answer leftAns = func(root.left);
        Answer rightAns = func(root.right);
        
        // Create an answer object for the current root node.
        Answer ans = new Answer(false, root.val, Integer.MIN_VALUE, Integer.MAX_VALUE);
        
        // Compute the minimum and maximum boundaries for the current subtree.
        ans.min = Math.min(leftAns.min, root.val);
        ans.max = Math.max(rightAns.max, root.val);
        
        // Accumulate the sum of the current node and its left and right subtrees.
        ans.sum = root.val + leftAns.sum + rightAns.sum;
        
        // Check if the current tree satisfies the BST property:
        // 1. Left subtree's max must be less than current root value.
        // 2. Right subtree's min must be greater than current root value.
        // 3. Both left and right subtrees must themselves be valid BSTs.
        if(leftAns.max < root.val && rightAns.min > root.val && leftAns.isBST && rightAns.isBST) {
            ans.isBST = true;
        }
        
        // If the current subtree is a valid BST, update the global maximum sum.
        if(ans.isBST) {
            maxSum = Math.max(maxSum, ans.sum);
        }
        
        // Return the accumulated answer of this subtree up to its parent.
        return ans;
    }
}
```

## Interview Tips
- Clarify with the interviewer how to handle an empty tree or a tree where all sums are negative (returning `0` is standard).
- Be prepared to write the helper class cleanly; interviewers love seeing object-oriented encapsulation for returning multiple states.
- Walk through a dry run with a small invalid BST to prove why checking `leftAns.max < root.val` and `rightAns.min > root.val` works correctly.

## Revision Checklist
- [ ] Understand why top-down validation fails or is inefficient for this problem.
- [ ] Memorize the base case configuration (`min = MAX_VALUE`, `max = MIN_VALUE`, `isBST = true`, `sum = 0`).
- [ ] Practice writing the bottom-up property aggregation step-by-step.
- [ ] Remember to handle negative sum constraints using `Math.max(0, maxSum)`.

## Similar Problems
- `Binary Tree Maximum Path Sum`
- `Validate Binary Search Tree`
- `Subtree of Another Tree`
- `Largest BST Subtree`

## Tags
`Tree` `Depth-First Search` `Binary Search Tree` `Binary Tree` `Dynamic Programming`
