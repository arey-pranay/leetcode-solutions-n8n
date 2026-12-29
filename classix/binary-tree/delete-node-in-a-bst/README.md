# Delete Node In A Bst

**Difficulty:** Medium  
**Language:** Java  
**Tags:** `Tree` `Binary Search Tree` `Binary Tree` `Recursion`  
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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null) return null;
        else if(root.val>key) root.left = deleteNode(root.left,key); // left child reassign delete krke
        else if(root.val<key) root.right = deleteNode(root.right,key); // right child reassign delete krke
        if(root.val==key){
            if(root.right==null && root.left == null) return null; // leaf node simply deleted
            // 1-child deletion rules
            if(root.right == null) return root.left;
            if(root.left == null) return root.right;
            
            // 2-child deletion would need inorder predecessor or successor
            TreeNode curr = root.right;
            while(curr.left!=null) curr=curr.left;
            root.val = curr.val;
            // reassigning after deleting the found node.
            root.right = deleteNode(root.right,curr.val);
        } 
        return root;
    }
}
```

---

---
## Quick Revision
Given a Binary Search Tree and a key, delete the node with that key while maintaining the BST property.
Recursively search for the node and handle four distinct cases: leaf node, one child, two children, or not found.

## Intuition
The "aha moment" in a BST is that structural modifications can be handled gracefully by leveraging the ordering property. When we need to delete a node with two children, we do not need to perform complex tree restructuring; instead, we can simply find its Inorder Successor (the minimum value in the right subtree), copy that successor's value into our current node, and then recursively delete that successor from the right subtree. This reduces the two-child deletion problem down to a simpler one-child or leaf deletion problem.

## Algorithm
1. Base Case: If the root is `null`, return `null` because the key is not present in the tree.
2. Search Phase: If the target key is less than `root.val`, recursively call `deleteNode` on `root.left` and reassign it to `root.left`.
3. Search Phase: If the target key is greater than `root.val`, recursively call `deleteNode` on `root.right` and reassign it to `root.right`.
4. Deletion Phase (Match Found): Once `root.val == key`, evaluate the children configurations:
   - If both left and right children are `null`, return `null` (deleting a leaf).
   - If the left child is `null`, return the right child.
   - If the right child is `null`, return the left child.
   - If both children exist, find the minimum node in the right subtree (`curr`), copy `curr.val` into `root.val`, and recursively delete `curr.val` from `root.right`.
5. Return the updated root back up the recursion stack.

## Concept to Remember
- Binary Search Tree (BST) structural and ordering invariants.
- Recursive tree traversal and pointer manipulation (reassignment).
- Inorder successor concept for handling nodes with two children.

## Common Mistakes
- Forgetting to reassign `root.left` or `root.right` during recursive calls, which leaves disconnected tree pointers.
- Not handling the case where the root itself is the node to be deleted with zero, one, or two children.
- Failing to properly handle leaf nodes, leading to dangling pointers or infinite loops.
- Confusing inorder predecessor and inorder successor logic when swapping node values.

## Complexity Analysis
- Time: O(H) - In the worst-case scenario, we traverse the height of the tree $H$. For a balanced BST, this is O(\log N), and for a skewed BST, it is O(N).
- Space: O(H) - The recursion stack consumes space proportional to the height of the tree $H$, which is O(\log N) on average and O(N) in the worst-case.

## Commented Code
```java
class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        // Base case: if the current subtree is empty, return null as the key is not found
        if(root == null) return null;
        // If the key to delete is smaller than the current node's value, it must lie in the left subtree
        else if(root.val > key) root.left = deleteNode(root.left, key); 
        // If the key to delete is greater than the current node's value, it must lie in the right subtree
        else if(root.val < key) root.right = deleteNode(root.right, key); 
        // Once we find the node matching the key, we handle the deletion based on its children
        if(root.val == key) {
            // Case 1: The node is a leaf node (has no children), simply return null to delete it
            if(root.right == null && root.left == null) return null; 
            // Case 2: The node has only a left child (right child is null), return the left child
            if(root.right == null) return root.left;
            // Case 3: The node has only a right child (left child is null), return the right child
            if(root.left == null) return root.right;
            
            // Case 4: The node has two children, find the inorder successor (smallest in the right subtree)
            TreeNode curr = root.right;
            // Traverse as far left as possible in the right subtree
            while(curr.left != null) curr = curr.left;
            // Replace the current node's value with the inorder successor's value
            root.val = curr.val;
            // Recursively delete the duplicate successor node from the right subtree
            root.right = deleteNode(root.right, curr.val);
        } 
        // Return the updated root pointer back up to the parent caller
        return root;
    }
}
```

## Interview Tips
- Clarify whether the interviewer expects value replacement (copying successor value) or actual node pointer swapping. Value replacement is usually cleaner and faster to code.
- Walk through a dry run with a simple tree containing a root with two children to demonstrate your understanding of the successor logic.
- Discuss how tree balancing affects time complexity and mention that repeated deletions without balancing can degrade a BST into a linked list.

## Revision Checklist
- [ ] Understand all 4 structural cases of node deletion (leaf, left-only, right-only, two-children).
- [ ] Remember why pointer reassignment (`root.left = ...`) is mandatory.
- [ ] Explain how the inorder successor strategy maintains the BST property.
- [ ] Analyze the time and space complexity in terms of tree height $H$.

## Similar Problems
- `Search in a Binary Search Tree`
- `Insert into a Binary Search Tree`
- `Lowest Common Ancestor of a Binary Search Tree`

## Tags
`Tree` `Binary Search Tree` `Binary Tree` `Recursion`
