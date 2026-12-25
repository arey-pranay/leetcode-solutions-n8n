# Binary Tree Preorder Traversal

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Tree` `Binary Tree` `Stack` `Depth-First Search` `Morris Traversal`  
**Time:** O(N)  
**Space:** O(1)

---

## Solution (java)

```java
class Solution {
    // Root LR
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        while(root!=null){
            if(root.left==null){ans.add(root.val);root = root.right;} // left child hai hi nhi, so no jhnjht (like inorder)
            else {
                TreeNode curr = root.left; // left subtree ka rightmost child dhundhna hai.
                while(curr.right != null && curr.right != root) curr = curr.right;
                if(curr.right == null){// thread lgana pdega. root ko ans me add kra, link bnayi, aur left subtree traverse krne nikl gye
                    ans.add(root.val);
                    curr.right = root; // thread lga diya
                    root = root.left; // ab root ka bacha hua part traverse hoga 2
                } else { // left subtree traverse hogya, purani link tod kr, root ko right pe bhej do
                    curr.right = null;
                    root = root.right;
                }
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
Solve it efficiently using Morris Traversal, which achieves $O(1)$ auxiliary space by temporarily modifying tree pointers to create threaded links.

## Intuition
The "aha moment" is realizing that we can avoid using an explicit stack or recursion call stack by leveraging the unused `right` pointers of rightmost nodes in left subtrees. By temporarily connecting a left subtree's rightmost node back to the current root, we create a temporary bridge (thread) that allows us to return to the parent node after exploring the left subtree, completely eliminating the need for extra memory.

## Algorithm
1. Initialize an empty result list `ans` and set a pointer `root` to the root of the tree.
2. While `root` is not null, check if `root.left` is null.
3. If `root.left` is null, add `root.val` to `ans` and move `root` to its right child (`root = root.right`).
4. If `root.left` is not null, find the rightmost node `curr` in the left subtree (`root.left`) whose right pointer is either null or points back to `root`.
5. If `curr.right` is null, establish a thread by setting `curr.right = root`, record `root.val` into `ans`, and move `root` to `root.left`.
6. If `curr.right` is not null (meaning the left subtree has already been visited), remove the thread by setting `curr.right = null`, and move `root` to `root.right`.

## Concept to Remember
- Tree Morphing / Threaded Binary Trees (Morris Traversal)
- Amortized Analysis (visiting edges a constant number of times)
- Space optimization bypassing the call stack or explicit arrays

## Common Mistakes
- Forgetting to remove the temporary threads, which leaves the tree mutated and malformed.
- Confusing preorder traversal order (Root -> Left -> Right) with inorder or postorder when adding nodes to the result list.
- Infinite loops caused by incorrectly checking `curr.right != root` when finding the predecessor.
- Modifying the original tree structure without restoring it by the end of the algorithm.

## Complexity Analysis
- Time: $O(N)$ - Every node and edge is traversed a constant number of times (at most twice: once to find the predecessor and once to traverse).
- Space: $O(1)$ - Auxiliary space is constant, ignoring the space required to store the output list.

## Commented Code
```java
class Solution {
    // Defines the method to perform preorder traversal using Morris Traversal
    public List<Integer> preorderTraversal(TreeNode root) {
        // Initializes the list to store the traversal result
        List<Integer> ans = new ArrayList<>();
        // Loops until all nodes have been visited
        while(root != null){
            // Checks if the current node has no left child
            if(root.left == null){
                // Adds the current node's value immediately (Root in Preorder)
                ans.add(root.val);
                // Moves to the right child since left subtree is non-existent
                root = root.right;
            } else {
                // Finds the rightmost node in the left subtree to create a thread
                TreeNode curr = root.left; 
                // Traverses right until the end of the left subtree or an existing thread is found
                while(curr.right != null && curr.right != root) curr = curr.right;
                // If no thread exists, we establish one and process the root node
                if(curr.right == null){
                    // Adds root value before exploring the left subtree (Preorder behavior)
                    ans.add(root.val);
                    // Creates the temporary thread pointing back to the root
                    curr.right = root; 
                    // Moves the root pointer to explore the left subtree
                    root = root.left; 
                } else { 
                    // If the thread already exists, the left subtree is fully visited
                    // Removes the temporary thread to restore the original tree structure
                    curr.right = null;
                    // Moves the root pointer to the right subtree to continue traversal
                    root = root.right;
                }
            }
        }
        // Returns the final preorder traversal list
        return ans;
    }
}
```

## Interview Tips
- Clarify whether modifying the input tree structure is allowed, as Morris Traversal temporarily mutates pointers.
- Be ready to explain why Morris Traversal achieves $O(1)$ space complexity compared to $O(H)$ for recursive or iterative approaches.
- Walk through a small test case manually to demonstrate how the threads are created and safely removed.
- Compare Morris Traversal with standard iterative and recursive solutions in terms of trade-offs (space vs. code readability and tree modification).

## Revision Checklist
- [ ] Understand how the predecessor is found in the left subtree.
- [ ] Remember when and why the thread is created vs. removed.
- [ ] Know why the node value is added before moving to the left child in preorder.
- [ ] Be able to write the Morris Traversal code completely bug-free from memory.

## Similar Problems
- Binary Tree Inorder Traversal
- Binary Tree Postorder Traversal
- Flatten Binary Tree to Linked List

## Tags
`Tree` `Binary Tree` `Stack` `Depth-First Search` `Morris Traversal`
