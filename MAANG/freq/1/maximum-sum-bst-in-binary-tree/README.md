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
Find the maximum sum of keys of any binary search tree sub-tree within a given binary tree.
Solve it by bottom-up post-order traversal using a custom helper class to simultaneously validate BST properties and calculate sums.

## Intuition
The "aha moment" comes from realizing that to validate whether a subtree is a valid BST and calculate its sum, we need information from both the left and right subtrees. Specifically, every node needs to know the minimum and maximum values of its left and right subtrees, whether those subtrees are already valid BSTs, and their total sum. By doing a post-order traversal, we can pass this information bottom-up. If both children are valid BSTs and the current node's value fits strictly between the maximum of the left subtree and the minimum of the right subtree, then the current subtree is also a valid BST, allowing us to update our global maximum sum.

## Algorithm
1. Define a helper class `Answer` to hold four fields: `isBST` (boolean), `sum` (integer), `max` (integer), and `min` (integer).
2. Initialize a global variable `maxSum` to `Integer.MIN_VALUE` to track the maximum BST sum encountered.
3. Write a recursive helper function `func(TreeNode root)` that returns an `Answer` object for the given node.
4. Base Case: If `root` is `null`, return an `Answer` where `isBST` is true, `sum` is 0, `min` is `Integer.MAX_VALUE`, and `max` is `Integer.MIN_VALUE`.
5. Recursively call `func` on `root.left` and `root.right` to get `leftAns` and `rightAns`.
6. Compute the current subtree's properties: `min` as the minimum of `leftAns.min` and `root.val`, `max` as the maximum of `rightAns.max` and `root.val`, and `sum` as the sum of `root.val`, `leftAns.sum`, and `rightAns.sum`.
7. Check if the current subtree is a valid BST: `leftAns.max < root.val`, `rightAns.min > root.val`, `leftAns.isBST`, and `rightAns.isBST`.
8. If it is a valid BST, update `maxSum` with the maximum of `maxSum` and `ans.sum`.
9. Return the `ans` object to the parent caller.
10. Finally, return `Math.max(0, maxSum)` from the main function to handle cases where all sums are negative.

## Concept to Remember
- **Bottom-Up Tree DP:** Aggregating validation results and metrics from children to solve problems on the current node.
- **BST Validation Invariants:** A subtree is a BST if and only if the left child's maximum is less than the root, the right child's minimum is greater than the root, and both children are valid BSTs.
- **Post-order Traversal pattern:** Essential when parent nodes depend on processed results from child nodes.

## Common Mistakes
- Failing to handle `null` child boundaries correctly, leading to incorrect min/max propagation.
- Forgetting to account for negative sums by not initializing or returning `Math.max(0, maxSum)`.
- Using top-down validation repeatedly, which leads to exponential time complexity ($O(N^2)$).
- Incorrectly updating global maximums when a subtree is *not* a BST.

## Complexity Analysis
- Time: O(N) - We visit every node in the binary tree exactly once during the post-order traversal, performing constant time work per node.
- Space: O(H) - The call stack uses space proportional to the height of the tree $H$, which is $O(N)$ in the worst-case skewed tree and $O(\log N)$ for a balanced tree.

## Commented Code
```java
class Solution {
    // Definition of the custom Answer class to pass multiple states up the recursion tree.
    class Answer{
        boolean isBST; // Flag to indicate if the current subtree is a valid BST
        int sum;       // Total sum of nodes in the current subtree
        int min;       // Minimum value in the current subtree
        int max;       // Maximum value in the current subtree
        
        // Constructor to initialize all properties of the Answer object
        Answer(boolean isBST, int sum, int max, int min){
            this.isBST = isBST; this.sum = sum; this.max = max; this.min = min;
        }
    }
    
    // Global variable to keep track of the maximum sum found across all valid BST subtrees
    int maxSum = Integer.MIN_VALUE;
    
    public int maxSumBST(TreeNode root) {
        // Start the recursive bottom-up traversal from the root
        func(root);
        // Return maxSum, but ensure 0 is returned if all BST sums are negative (or tree is empty)
        return Math.max(0, maxSum);
    }
    
    public Answer func(TreeNode root){
        // Base case: If node is null, it's a valid BST with sum 0, and extreme min/max values
        if(root == null) return new Answer(true, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        
        // Recursively compute the answer for the left and right subtrees
        Answer leftAns = func(root.left);
        Answer rightAns = func(root.right);
        
        // Create an answer object for the current node
        Answer ans = new Answer(false, root.val, Integer.MIN_VALUE, Integer.MAX_VALUE);
        
        // Update the min and max for the current subtree
        ans.min = Math.min(leftAns.min, root.val);
        ans.max = Math.max(rightAns.max, root.val);
        
        // Aggregate the sum of the current node and both its valid children subtrees
        ans.sum += leftAns.sum + rightAns.sum;
        
        // Check if the current subtree satisfies the BST conditions
        if(leftAns.max < root.val && rightAns.min > root.val && leftAns.isBST && rightAns.isBST) {
            ans.isBST = true;
        }
        
        // If the current subtree is a valid BST, update the global maximum sum
        if(ans.isBST) {
            maxSum = Math.max(maxSum, ans.sum);
        }
        
        // Return the aggregated answer for this subtree up to its parent
        return ans;
    }
}
```

## Interview Tips
- Clearly articulate why an $O(N)$ bottom-up approach is chosen over a top-down $O(N^2)$ validation.
- State the purpose of the custom class clearly before writing code.
- Explicitly mention edge cases such as single-node trees, all negative values, and completely unbalanced trees.
- Walk through a small dry-run example to prove how `min` and `max` bubble up correctly.

## Revision Checklist
- [ ] Understand why post-order traversal is necessary.
- [ ] Memorize the four fields needed in the helper return class.
- [ ] Recall the base case initialization values for `min` and `max`.
- [ ] Remember to handle the edge case where the maximum sum can be zero.

## Similar Problems
- `Binary Search Tree Iterator`
- `Validate Binary Search Tree`
- `Largest BST Subtree`
- `Binary Tree Maximum Path Sum`

## Tags
`Tree` `Depth-First Search` `Binary Search Tree` `Binary Tree` `Dynamic Programming`
