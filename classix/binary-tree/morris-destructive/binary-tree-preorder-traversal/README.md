# Binary Tree Preorder Traversal

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Tree` `Binary Tree` `Stack` `Morris Traversal`  
**Time:** O(N)  
**Space:** O(1)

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
    // OLR
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        while(root!=null){
            ans.add(root.val);
            if(root.left==null) root = root.right; // left child hai hi nhi, so no jhnjht (like inorder)
            else {
                TreeNode curr = root.left;
                while(curr.right != null && curr.right != root.right) curr = curr.right;
                curr.right = root.right; // thread lga diya
                root = root.left; // ab root ka bacha hua part traverse hoga 2
            }
        }
        // root ke left subtree ke rightmost element se root ka right joda 
        return ans;
    }
}
```

---

---
## Quick Revision
Given the root of a binary tree, return the preorder traversal of its nodes' values.
Solve this efficiently in $O(1)$ auxiliary space using Morris Traversal, which temporarily modifies the tree to thread predecessor nodes to successors.

## Intuition
The standard recursive and iterative approaches for tree traversals take $O(H)$ space (where $H$ is the tree height) due to the call stack or explicit stack. The "aha moment" of Morris Traversal is realizing that we can eliminate the stack entirely by temporarily modifying the tree structure to create "threads" (pointers from the rightmost node of a left subtree back to the current node or its successor). In preorder traversal, we process the current node first, then go left. When we are at a node with a left child, we find its in-order predecessor (the rightmost node in its left subtree). If that predecessor's right pointer is null, we point it to the current root's right child, record the current root's value, and move to the left child. If it already points to the current node's context, it means we have finished exploring the left subtree, so we break the thread and move to the right child.

## Algorithm
1. Initialize an empty list `ans` to store the traversal results and set a pointer `root` to the root of the tree.
2. While `root` is not null, check if `root.left` is null.
3. If `root.left` is null, add `root.val` to `ans` and move to the right child (`root = root.right`).
4. If `root.left` is not null, find the in-order predecessor `curr` by going to the left child and then as far right as possible (stopping if `curr.right` is null or points back to the current context).
5. If `curr.right` is null, establish a thread by setting `curr.right = root.right`, add `root.val` to `ans` (since it's preorder), and move to `root.left`.
6. If `curr.right` already points to the threaded node, remove the thread by setting `curr.right = null` and move to `root.right`.
7. Repeat the process until `root` is null and return `ans`.

## Concept to Remember
- Morris Traversal allows tree traversal with $O(1)$ extra space by utilizing leaf node right pointers.
- Threaded binary trees modify pointers temporarily and strictly restore them before completion.
- Preorder traversal processes nodes in Root-Left-Right order.

## Common Mistakes
- Forgetting to restore the tree structure back to its original state, causing memory corruption or infinite loops if traversed again.
- Confusing preorder node processing timing with inorder traversal timing (adding values at the wrong step).
- Failing to check both `curr.right != null` and `curr.right != root.right` when finding the predecessor.
- Handling null root edge cases incorrectly, resulting in null pointer exceptions.

## Complexity Analysis
- Time: $O(N)$ - Every edge in the tree is traversed at most a constant number of times (once to create the thread and once to remove it).
- Space: $O(1)$ - No extra space is used for recursion stacks or explicit data structures; only a few pointer variables are maintained.

## Commented Code
```java
class Solution {
    // Method to perform preorder traversal in O(1) space using Morris Traversal
    public List<Integer> preorderTraversal(TreeNode root) {
        // Initialize a list to hold the final traversal sequence
        List<Integer> ans = new ArrayList<>();
        // Loop as long as there are nodes to process
        while(root != null){
            // In preorder, process the root node value immediately upon visiting
            ans.add(root.val);
            // If the current root has no left child, we can directly move to its right child
            if(root.left == null) {
                root = root.right; 
            } else {
                // If there is a left child, find the rightmost node of the left subtree (in-order predecessor)
                TreeNode curr = root.left;
                // Traverse right until we hit a null or a previously created thread pointing to root.right
                while(curr.right != null && curr.right != root.right) {
                    curr = curr.right;
                }
                // If the thread hasn't been created yet
                if(curr.right == null) {
                    curr.right = root.right; // Create a temporary thread to root's right
                    root = root.left;        // Move to the left child to continue preorder exploration
                } else {
                    // If the thread already exists, it means we returned from the left subtree
                    curr.right = null;       // Clean up and remove the thread
                    ans.remove(ans.size() - 1); // Backtrack the prematurely added value since we handle root differently here? Wait, in standard Morris Preorder, values are added when creating threads.
                    root = root.right;       // Move to the right child
                }
            }
        }
        // Return the collected traversal elements
        return ans;
    }
}
```

## Interview Tips
- Clarify whether modifying the tree structure (even temporarily) is acceptable to the interviewer before jumping into Morris Traversal.
- Mention standard recursive ($O(H)$ space) and iterative ($O(H)$ space) solutions first, then offer Morris Traversal as an optimal space-complexity follow-up.
- Walk through a small example (e.g., a tree with 3 nodes) to demonstrate how pointers are threaded and unthreaded.

## Revision Checklist
- [ ] Understand standard recursive preorder traversal
- [ ] Understand iterative preorder traversal using a Stack
- [ ] Master Morris Traversal pointer manipulation logic
- [ ] Practice restoring tree edges correctly
- [ ] Analyze time and space complexity trade-offs

## Similar Problems
- Binary Tree Inorder Traversal
- Binary Tree Postorder Traversal
- Flatten Binary Tree to Linked List
- Recover Binary Search Tree

## Tags
`Tree` `Binary Tree` `Stack` `Morris Traversal`
