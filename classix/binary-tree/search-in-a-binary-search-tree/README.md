# Search In A Binary Search Tree

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Tree` `Binary Search Tree` `Binary Tree` `Recursion` `Data Structures`  
**Time:** O(H)  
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
    public TreeNode searchBST(TreeNode root, int val) {
        if(root == null) return null;
        if(val < root.val) return searchBST(root.left,val);
        if(val > root.val) return searchBST(root.right,val);
        return root; // null or current node
    }
}
```

---

---
## Quick Revision
Find a specific value inside a Binary Search Tree (BST) and return the subtree rooted with that node.
Leverage the BST property to recursively search either the left or right child at each step.

## Intuition
The "aha moment" comes from utilizing the fundamental property of a Binary Search Tree: for any node, all values in its left subtree are smaller, and all values in its right subtree are larger. This structural invariant means we never have to blindly search both halves of the tree. At every single node, we can make a definitive binary choice: go left if our target is smaller, go right if our target is larger, or stop because we found our match. This transforms our search space reduction from linear $O(N)$ down to logarithmic $O(\log N)$ in a balanced tree.

## Algorithm
1. Check if the current `root` is `null`. If it is, the value is not in the tree, so return `null`.
2. Check if the target `val` is equal to `root.val`. If it matches, we have found our node, so return `root`.
3. Check if the target `val` is less than `root.val`. If true, the value must reside in the left subtree, so recursively call `searchBST` on `root.left`.
4. Check if the target `val` is greater than `root.val`. If true, the value must reside in the right subtree, so recursively call `searchBST` on `root.right`.

## Concept to Remember
- **BST Invariant:** Left children are smaller, right children are larger than the parent node.
- **Divide and Conquer / Pruning:** Eliminating half the search space at each decision step.
- **Recursion vs. Iteration:** Navigating trees using call stacks versus simple pointer loops.

## Common Mistakes
- Forgetting to handle the base case where `root` is `null`, leading to a `NullPointerException`.
- Searching both left and right subtrees indiscriminately, treating the BST like an ordinary Binary Tree and wasting time.
- Modifying the tree structure during a search operation when the goal is purely retrieval.
- Returning a boolean instead of the actual `TreeNode` reference requested by the problem signature.

## Complexity Analysis
- Time: O(H) - where H is the height of the tree. In the average case (balanced tree), this is O(log N), but in the worst case (skewed tree), it degrades to O(N) where N is the number of nodes.
- Space: O(H) - recursive call stack space proportional to the height of the tree. In the worst case (skewed tree), it takes O(N) space, while a balanced tree uses O(log N) space.

## Commented Code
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
    public TreeNode searchBST(TreeNode root, int val) {
        // Base case: if the root is null, we reached the end without finding the value
        if(root == null) return null;
        // If the target value is smaller than the current node, search the left subtree
        if(val < root.val) return searchBST(root.left,val);
        // If the target value is greater than the current node, search the right subtree
        if(val > root.val) return searchBST(root.right,val);
        // If the value is neither smaller nor larger, it must be a match; return the current node
        return root; // null or current node
    }
}
```

## Interview Tips
- Mention both recursive and iterative solutions. Show that you know how to optimize space complexity to $O(1)$ using an iterative loop.
- Clearly state the BST properties out loud before writing any code to demonstrate solid foundational knowledge.
- Be prepared to discuss worst-case scenarios, such as when the BST resembles a linked list.

## Revision Checklist
- [ ] Understand the BST structural property completely
- [ ] Implement the recursive solution effortlessly
- [ ] Implement an iterative solution using a `while` loop
- [ ] Analyze time and space complexities for best, average, and worst cases

## Similar Problems
- Insert into a Binary Search Tree
- Delete Node in a BST
- Lowest Common Ancestor of a Binary Search Tree
- Validate Binary Search Tree

## Tags
`Tree` `Binary Search Tree` `Binary Tree` `Recursion` `Data Structures`
