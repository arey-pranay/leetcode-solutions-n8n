# Insert Into A Binary Search Tree

**Difficulty:** Medium  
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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root == null) return new TreeNode(val);

        if(val < root.val) {
            if(root.left == null) root.left = new TreeNode(val); 
            else insertIntoBST(root.left,val);
        }
        else{
            if(root.right == null) root.right = new TreeNode(val); 
            else insertIntoBST(root.right,val);
        }
      
        return root; 
    }
}
```

---

# Insert Into A

## My Notes
just wow, nice and clean simple.
