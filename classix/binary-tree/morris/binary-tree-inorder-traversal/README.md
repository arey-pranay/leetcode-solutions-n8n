# Binary Tree Inorder Traversal

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Array`  
**Time:** See complexity section  
**Space:** See complexity section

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
    public List<Integer> inorderTraversal(TreeNode root) {
        // morris inorder traversal
            // inorder means left then root then right
                // if left is null, then just add root.val, then go right
                // otherwise, create a link from left subtree's rightmost child, to our root
                    // and then go on and traverse left
                    // you'll encounter the newly created link, where node.right = root
                    // at that time you need to realize that you have completed the left subtree, print root and go right
        // beautiful: O(1) space, though O(n^2) time. But we are making arr here, insted of printing, so O(n) space, lol
        ArrayList<Integer> arr = new ArrayList<>();
        TreeNode prev = null;
        while(root != null){
            if(root.left==null) {arr.add(root.val); root = root.right;}
            else {
                prev = root.left;
                while(prev.right != null && prev.right != root) prev = prev.right;
                if(prev.right == null){ // found the rightmost child for the first time, let's connect it to root
                    prev.right = root;
                    root = root.left;
                } else { // prev.right = root then right is already connected to root, so go up now. left subtree done
                    arr.add(root.val);
                    root = prev.right;
                    root = root.right;
                }
            }
        }
        return arr; 
    }
}
```

---

---
## Quick Revision
Given a binary tree, return the inorder (Left, Root, Right) traversal of its nodes' values.
Solve it efficiently using Morris Traversal, which modifies tree pointers to eliminate recursion and explicit stack usage.

## Intuition
The "aha moment" in Morris Traversal comes from the realization that we can temporarily repurpose the unused `right` pointers of the binary
