# Maximum Width Of Binary Tree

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

// Using 1-based indexing
// Nodes at a level = 2^(n-1)
// Nodes in the entire tree = (2^n)-1

class Solution {
    public record Node(TreeNode node,int position){}
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Node> q = new LinkedList<>();
        q.add(new Node(root,0));
        int maxWidth = 0;
        while(!q.isEmpty()){
            int sz = q.size();
            int minPosition=0,maxPosition=0;
            for(int i=0;i<sz;i++){
                Node curr = q.poll();
                TreeNode currNode = curr.node();
                int k = curr.position();
                if(currNode.left != null) q.offer(new Node(currNode.left,2*k + 1));
                if(currNode.right != null) q.offer(new Node(currNode.right,2*k + 2));
                if(i==0) minPosition = k;
                if(i==sz-1) maxPosition = k;
            }
            maxWidth = Math.max(maxWidth, maxPosition-minPosition+1);
        }
        return maxWidth;
    }
}

```

---

---
## Quick Revision
Finds the maximum width of a binary tree, where width is the distance between the leftmost and rightmost non-null nodes at any level, accounting for null nodes as if the tree were a complete binary tree.
Solved using Breadth-First Search (BFS) combined with 1-based heap-style index tracking for each node's position.

## Intuition
The core challenge is that some nodes between the leftmost and right
