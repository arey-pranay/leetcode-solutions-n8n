# Binary Tree Postorder Traversal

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
    //LRO
    
    
    // USING DESTRUCTIVE TREE FLATTENING
        // pro: ki simpler aur faster hai maybe
        // con: ki tree tut gya 
    public List<Integer> postorderTraversal(TreeNode root) {
   //    postorder = left right root , preorder = root left right
    //    reverse postorder = root right left -- implementing
    //    rev po can be implemented simliar to preorder, just exchange right and left
        List<Integer> ans = new ArrayList<>();
        // isme 2 threads bnege, Left to right and right to root
        while(root!=null){
            ans.add(root.val);
            if(root.right == null) root = root.left;
            else{
                TreeNode curr = root.right; // right subtree ke leftmost child ko root ke left se jodna hai, to come back later
                while(curr.left != null) curr=curr.left; // will stop when leaf, or thread is found
                curr.left = root.left;
                root = root.right;
            }
        }
        Collections.reverse(ans);
        return ans;

    }
}

// destructive tree , same tree dobara nahi banega 
```

---

---
## Quick Revision
Traverse a binary tree in postorder (Left-Right-Root) without using recursion or an explicit stack.
Solve it using Morris Traversal by temporarily modifying tree pointers and reversing the result.

## Intuition
Standard postorder is Left -> Right -> Root. If we reverse this order, we get Root -> Right -> Left, which mirrors the standard preorder traversal (Root -> Left -> Right). We can perform a modified Morris Preorder traversal (visiting the root, then the right subtree, then the left subtree) to collect nodes in `[Root, Right, Left]` order using O(1) extra space. Finally, reversing this collected list yields the exact postorder sequence `[Left, Right, Root]`.

## Algorithm
1. Initialize an empty list `ans` to store the traversal values and a pointer `root` to the root of the tree.
2. While `root` is not null:
   - If `root.right` is null, add `root.val` to `ans`, and move to its left child (`root = root.left`).
   - If `root.right` is not null, find the leftmost node in the right subtree (`curr`).
   - Connect `curr.left` to `root.left` to establish a temporary thread.
   - Add `root.val` to `ans`, and move to its right child (`root = root.right`).
3. After the traversal loop completes, reverse the elements in `ans` to convert the Root-Right-Left sequence into the correct Left-Right-Root postorder sequence.
4. Return `ans`.

## Concept to Remember
- Morris Traversal allows tree traversal with O(1) auxiliary space by mutating tree pointers temporarily.
- Mirroring standard traversals (e.g., swapping left and right traversal priorities) to simplify inverse traversal problems.
- Destructive algorithms that alter data structures and the implications of leaving structures modified if state needs preservation.

## Common Mistakes
- Forgetting to reverse the final output list, which leaves the traversal in Root-Right-Left order instead of Left-Right-Root.
- Incorrectly handling thread creation and pointer updates, leading to infinite loops.
- Failing to account for the destructive nature of Morris Traversal, which modifies the tree's left and right pointers during execution.
- Confusing left and right child assignments when modifying the mirror preorder traversal logic.

## Complexity Analysis
- Time: O(N) - Each node is visited a constant number of times (at most twice: once to establish the thread and once to traverse it).
- Space: O(1) - Auxiliary space is constant, ignoring the space required for the output list.

## Commented Code
```java
class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        // Create a list to store the traversal results
        List<Integer> ans = new ArrayList<>();
        
        // Loop until the current root pointer becomes null
        while(root != null) {
            // Add the current node value to the result list first (part of Root-Right-Left logic)
            ans.add(root.val);
            
            // If there is no right subtree, simply move to the left child
            if(root.right == null) {
                root = root.left;
            } else {
                // Find the leftmost child in the right subtree to create a thread back to the left subtree
                TreeNode curr = root.right;
                while(curr.left != null) {
                    curr = curr.left;
                }
                
                // Establish the temporary thread by pointing the leftmost node's left to root's left
                curr.left = root.left;
                
                // Move the root pointer to the right child to continue the mirror preorder traversal
                root = root.right;
            }
        }
        
        // Reverse the accumulated list to transform Root-Right-Left into Left-Right-Root (postorder)
        Collections.reverse(ans);
        
        // Return the final postorder traversal list
        return ans;
    }
}
```

## Interview Tips
- Clearly state upfront that you are using Morris Traversal to achieve O(1) space complexity.
- Acknowledge that this approach is "destructive" because it temporarily modifies tree pointers during execution.
- Be prepared to discuss the trade-offs between recursive/stack-based approaches (O(N) space) and Morris Traversal (O(1) space, modified tree).
- Walk through a small example to demonstrate how the pointer threads are created and followed.

## Revision Checklist
- [ ] Understand the mirror logic of Postorder vs Preorder
- [ ] Memorize how to find the leftmost node of the right subtree
- [ ] Remember to reverse the final result list
- [ ] Know how to explain O(1) space complexity via Morris Traversal

## Similar Problems
- Binary Tree Preorder Traversal
- Binary Tree Inorder Traversal
- Flatten Binary Tree to Linked List

## Tags
`Tree` `Binary Tree` `Stack` `Morris Traversal`
