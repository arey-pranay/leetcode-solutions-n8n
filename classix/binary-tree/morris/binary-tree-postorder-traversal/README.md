# Binary Tree Postorder Traversal

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Tree` `Binary Tree` `Stack` `Morris Traversal`  
**Time:** O(N)  
**Space:** O(1)

---

## Solution (java)

```java
class Solution {
    //LRO
    public List<Integer> postorderTraversal(TreeNode root) {
   //    postorder = left right root , preorder = root left right
    //    and the reverses postorder = root right left -- implementing
    //    rev postorder can be implemented simliar to preorder, just exchange right and left
        List<Integer> ans = new ArrayList<>();
        while(root!=null){
            if(root.right==null){ans.add(root.val);root = root.left;} // left child hai hi nhi, so no jhnjht (like inorder)
            else {
                TreeNode curr = root.right; // right subtree ka leftmost child dhundhna hai.
                while(curr.left != null && curr.left != root) curr = curr.left;
                if(curr.left == null){// thread lgana pdega. root ko ans me add kra, link bnayi, aur left subtree traverse krne nikl gye
                    ans.add(root.val);
                    curr.left = root; // thread lga diya
                    root = root.right; // ab root ka bacha hua part traverse hoga 
                } else { // right subtree traverse hogya, purani link tod kr, root ko left pe bhej do
                    curr.left = null;
                    root = root.left;
                }
            }
        }
        Collections.reverse(ans);
        return ans;

    }
}

```

---

---
## Quick Revision
Traverse a binary tree in Left-Right-Root order without using extra recursion stack space.
Use Morris Traversal by modifying tree pointers temporarily and reversing the resulting list.

## Intuition
Standard postorder traversal visits the left subtree, right subtree, and then the root. The key "aha moment" is realizing that postorder (Left-Right-Root) is the exact reverse of a modified preorder traversal (Root-Right-Left). By performing a Morris Traversal—which uses threaded binary trees to eliminate the need for an explicit stack or recursion—we can visit nodes in Root-Right-Left order. Storing these values and reversing the final list yields the correct postorder sequence in optimal space.

## Algorithm
1. Initialize an empty list `ans` to store the traversal results and set a pointer `root` to the root of the tree.
2. While `root` is not null:
   a. If `root.right` is null, add `root.val` to `ans` and move `root` to its left child.
   b. If `root.right` is not null, find the leftmost node in the right subtree (`curr`), ensuring it does not loop back to `root`.
   c. If `curr.left` is null, establish a thread by setting `curr.left = root`, add `root.val` to `ans`, and move `root` to its right child.
   d. If `curr.left` is already pointing to `root`, remove the thread by setting `curr.left = null`, and move `root` to its left child.
3. After the traversal loop completes, reverse the `ans` list to transform the Root-Right-Left order into the final Left-Right-Root postorder sequence.
4. Return the `ans` list.

## Concept to Remember
- Morris Traversal allows tree traversal in $O(1)$ auxiliary space.
- Threaded Binary Trees make use of predecessor pointers to bypass the recursion stack.
- Postorder traversal can be modeled as the reverse of a symmetric preorder traversal variant.

## Common Mistakes
- Forgetting to reverse the final output list, resulting in a Root-Right-Left traversal instead of postorder.
- Not resetting or breaking the temporary threads (`curr.left = null`), which causes infinite loops or corrupted tree structures.
- Confusing the left and right pointer logic required to adapt preorder into the reverse-postorder pattern.
- Failing to handle edge cases such as a completely empty (`null`) root node.

## Complexity Analysis
- Time: O(N) - Every edge in the tree is traversed at most a constant number of times (finding predecessors and following threads).
- Space: O(1) - No extra memory is used for recursion or explicit stacks, excluding the output list.

## Commented Code
```java
class Solution {
    // Main method to perform postorder traversal iteratively with O(1) space
    public List<Integer> postorderTraversal(TreeNode root) {
        // Initialize a list to store the values in Root-Right-Left order initially
        List<Integer> ans = new ArrayList<>();
        
        // Loop until the current root pointer becomes null
        while(root != null) {
            // Case 1: If there is no right child, process root and move left
            if(root.right == null) {
                ans.add(root.val); // Add current node value
                root = root.left;  // Move to the left child
            } 
            else {
                // Case 2: There is a right subtree; find the leftmost node in it (predecessor in this variant)
                TreeNode curr = root.right; 
                while(curr.left != null && curr.left != root) {
                    curr = curr.left; // Traverse down to find the leftmost node or existing thread
                }
                
                // If thread does not exist, create it and visit root
                if(curr.left == null) {
                    ans.add(root.val); // Record root value in Root-Right-Left sequence
                    curr.left = root;  // Establish the temporary thread back to root
                    root = root.right; // Move root to its right child to explore right subtree
                } 
                // If thread already exists, remove it and move left
                else { 
                    curr.left = null;  // Break the thread to restore the original tree structure
                    root = root.left;  // Move root to its left child
                }
            }
        }
        
        // Reverse the Root-Right-Left list to get the final Left-Right-Root postorder sequence
        Collections.reverse(ans);
        
        // Return the final traversed list
        return ans;
    }
}
```

## Interview Tips
- Clarify whether modifying the tree structure temporarily (Morris Traversal) is acceptable in the interview context.
- Walk through a small tree dry-run to prove how threads are created and destroyed safely.
- Be prepared to compare Morris Traversal against standard recursive and iterative stack-based approaches in terms of trade-offs.

## Revision Checklist
- [ ] Understand how Morris Traversal works using threaded pointers.
- [ ] Remember the relation between postorder and reversed modified preorder.
- [ ] Practice writing the pointer-finding loop without off-by-one errors.
- [ ] Ensure tree structure is fully restored at the end of traversal.

## Similar Problems
- Binary Tree Preorder Traversal
- Binary Tree Inorder Traversal
- Flatten Binary Tree to Linked List

## Tags
`Tree` `Binary Tree` `Stack` `Morris Traversal`
