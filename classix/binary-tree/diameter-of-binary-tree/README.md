# Diameter Of Binary Tree

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Tree` `Depth-First Search` `Binary Tree`  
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
    int max = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        diameterFor(root);
        return max;
    }
    public int diameterFor(TreeNode root){
        if(root==null) return 0;
        // a node's diameter is its left diameter + right diameter
        int ld = diameterFor(root.left);
        int rd = diameterFor(root.right);
        max = Math.max(max,ld+rd); // current node pe diameter ki value is leftdiameter + right diameter
        return Math.max(ld,rd)+1; // parent ko hum max value hi denge, kyuki dono me se longer path lena hai isme
    }
}
```

---

---
## Quick Revision
Find the length of the longest path between any two nodes in a binary tree, which may or may not pass through the root.
Solve it recursively using depth-first search (DFS) by computing the height of left and right subtrees at each node while updating the global maximum diameter.

## Intuition
The diameter of a binary tree at any given node is defined as the length of the longest path passing through that node, which is simply the sum of the heights of its left and right subtrees. 
The "aha moment" is realizing we don't need to compute heights and diameters separately. As we traverse the tree via post-order DFS to calculate the height of each subtree, we can simultaneously calculate the potential diameter passing through the current node and update a global maximum tracker.

## Algorithm
1. Initialize a global variable `max` to 0 to keep track of the maximum diameter found so far.
2. Define a helper function `diameterFor(root)` that takes a tree node and returns its height.
3. Base case: If the current node is `null`, return 0 because its height is 0.
4. Recursively call `diameterFor(root.left)` to get the height of the left subtree (`ld`).
5. Recursively call `diameterFor(root.right)` to get the height of the right subtree (`rd`).
6. Update the global `max` with the maximum of its current value and `ld + rd` (the path length through the current node).
7. Return the height of the current node to its parent, which is `Math.max(ld, rd) + 1`.
8. In the main function, call the helper method starting from the root and return the final `max` value.

## Concept to Remember
- Binary Tree DFS and Recursion (Post-order traversal).
- Tree Height vs. Tree Diameter relationship.
- Global state management inside recursive tree algorithms.
- Bottom-up problem solving where subproblem results propagate up to parents.

## Common Mistakes
- Confusing tree height (max edges/nodes from node to leaf) with tree diameter (total nodes/edges on path between two leaves).
- Forgetting that the longest path might not pass through the root node.
- Resetting or failing to properly scope the maximum diameter tracker variable across recursive calls.
- Returning the diameter sum up the recursion tree instead of returning the single-branch height (`Math.max(ld, rd) + 1`).

## Complexity Analysis
- Time: O(N) - We visit every node in the binary tree exactly once during the post-order traversal.
- Space: O(H) - The call stack depth is proportional to the height of the tree $H$, which is $O(N)$ in the worst case (skewed tree) and $O(\log N)$ in the best case (balanced tree).

## Commented Code
```java
class Solution {
    // Global variable to keep track of the maximum diameter encountered so far
    int max = 0;
    
    // Main function required by LeetCode to initiate the diameter calculation
    public int diameterOfBinaryTree(TreeNode root) {
        // Kick off the recursive depth-first search starting from the root
        diameterFor(root);
        // After traversal completes, return the maximum diameter found
        return max;
    }
    
    // Helper function that computes the height of a node and updates the global diameter
    public int diameterFor(TreeNode root){
        // Base case: if the node is null, its height is 0
        if(root == null) return 0;
        
        // Recursively find the height of the left subtree
        int ld = diameterFor(root.left);
        // Recursively find the height of the right subtree
        int rd = diameterFor(root.right);
        
        // The path length passing through the current node is left height + right height
        // Update the global maximum if this path is longer than previous ones
        max = Math.max(max, ld + rd);
        
        // Return the height of the current node to the parent: 
        // the taller of the two subtrees plus 1 for the current node itself
        return Math.max(ld, rd) + 1;
    }
}
```

## Interview Tips
- Clarify whether diameter is measured in terms of edges (number of connections) or nodes. LeetCode standard is edges, which matches `ld + rd`.
- Explain your choice of post-order traversal clearly: why do we need left and right children results *before* computing the parent's value?
- Discuss space complexity trade-offs, mentioning the call stack space used by recursion.
- Mention how you avoid redundant calculations by computing height and diameter in a single pass.

## Revision Checklist
- [ ] Understand why post-order traversal is used.
- [ ] Explain the difference between node height and tree diameter.
- [ ] Trace the recursive calls on a simple binary tree on paper.
- [ ] Implement the solution cleanly from scratch without looking at notes.

## Similar Problems
- `Binary Tree Maximum Path Sum`
- `Diameter of N-Ary Tree`
- `Longest Path With Different Characters`
- `Balanced Binary Tree`

## Tags
`Tree` `Depth-First Search` `Binary Tree`
