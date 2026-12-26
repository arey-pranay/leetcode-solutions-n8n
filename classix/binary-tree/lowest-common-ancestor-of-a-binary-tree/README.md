# Lowest Common Ancestor Of A Binary Tree

**Difficulty:** Medium  
**Language:** Java  
**Tags:** `Tree` `Depth-First Search` `Binary Tree` `Recursion`  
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
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // 5,2 same side but one of them is ans
        // 6,2 same side but need to find ans
        // 2,0 different side
        if(root == null || root.val == p.val || root.val == q.val) return root;
        TreeNode leftFound = lowestCommonAncestor(root.left,p,q);
        TreeNode rightFound = lowestCommonAncestor(root.right,p,q);
        if(leftFound != null && rightFound != null) return root; // agr koi side null nhi aayi, mtlb curr root hi lca hai, kyuki 1 left me hai node, aur ek right me hai
        return leftFound != null ? leftFound : rightFound; // agr ek side null aayi, mtlb dusra wala jo node hai, wo pehle wale ke niche hai, so LCA is jo bhi milgya
    }
}
```

---

---
## Quick Revision
Finds the lowest node in a binary tree that has both target nodes as descendants.
Recursively search left and right subtrees; if both return non-null, the current node is the LCA.

## Intuition
The core insight is post-order traversal combined with recursive state propagation. As we search for nodes `p` and `q` down the tree, each subtree reports back what it found: either `null` (neither `p` nor `q` is in this subtree), one of the targets (meaning one was found), or the LCA itself. If our current root matches `p` or `q`, we immediately return it. When both left and right recursive calls return non-null results, it mathematically guarantees that `p` lies in one subtree and `q` in the other, making the current node the lowest common ancestor. If only one side returns a non-null node, it propagates that node upward, meaning both targets (or their existing LCA) reside on that single side.

## Algorithm
1. Check base cases: If the current `root` is `null`, or if its value matches `p`'s value or `q`'s value, return the `root`.
2. Recursively call `lowestCommonAncestor` on the left child and store the result in `leftFound`.
3. Recursively call `lowestCommonAncestor` on the right child and store the result in `rightFound`.
4. Check if both `leftFound` and `rightFound` are non-null. If they are, the current `root` is the LCA; return `root`.
5. If one side is null and the other is not, return the non-null result (which propagates the found node or the already-determined LCA upward).
6. If both sides are null, return `null`.

## Concept to Remember
- Binary Tree Post-order Traversal (process children before making a decision at the parent).
- Recursive state propagation (bubbling up results from subtrees).
- Divide and conquer strategy applied to tree structures.

## Common Mistakes
- Comparing node values instead of node references (e.g., `root.val == p.val` fails if values can be duplicated, though typical LC problems guarantee unique values).
- Forgetting to handle the base case where the current node itself is `p` or `q`.
- Assuming the tree is a Binary Search Tree and attempting to use BST properties (this is a general Binary Tree).
- Returning the wrong child pointer when only one side is non-null.

## Complexity Analysis
- Time: O(N) - In the worst-case scenario, we may need to visit every node in the binary tree once, where N is the number of nodes.
- Space: O(H) - The recursive call stack consumes space proportional to the height H of the tree, which is O(N) in the worst case (skewed tree) and O(log N) in the best case (balanced tree).

## Commented Code
```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // Base case 1: If the root is null, we've hit a dead end, return null.
        // Base case 2: If the current root matches p or q, return this root because either 
        // the target is found, or it's an ancestor of the other target.
        if (root == null || root.val == p.val || root.val == q.val) return root;
        
        // Recursively search for p and q in the left subtree.
        TreeNode leftFound = lowestCommonAncestor(root.left, p, q);
        
        // Recursively search for p and q in the right subtree.
        TreeNode rightFound = lowestCommonAncestor(root.right, p, q);
        
        // If neither left nor right are null, it means p was found in one subtree 
        // and q was found in the other. Therefore, the current root is their LCA.
        if (leftFound != null && rightFound != null) return root; 
        
        // If one side is null, pass up the non-null result. This means either 
        // one target (or the LCA itself) was found on that side, or both are on that side.
        return leftFound != null ? leftFound : rightFound; 
    }
}
```

## Interview Tips
- Clarify whether `p` and `q` are guaranteed to exist in the tree. (This solution assumes they do).
- State clearly that this solution does not require a BST and works on any general binary tree.
- Walk through a small example (e.g., finding LCA of nodes with values 6 and 2) to demonstrate the bubbling up of non-null values.

## Revision Checklist
- [ ] Understand why post-order traversal is used.
- [ ] Explain why returning `root` when `root == p || root == q` is correct.
- [ ] Trace the exact execution path when `p` and `q` are in different subtrees.
- [ ] Trace the execution path when one node is an ancestor of the other.

## Similar Problems
- `Lowest Common Ancestor of a Binary Search Tree`
- `Lowest Common Ancestor of a Deepest Leaves`
- `Lowest Common Ancestor of a Binary Tree IV`

## Tags
`Tree` `Depth-First Search` `Binary Tree` `Recursion`
