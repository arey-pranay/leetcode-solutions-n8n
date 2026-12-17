# Binary Tree Inorder Traversal

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Stack` `Tree` `Depth-First Search` `Binary Tree`  
**Time:** O(n)  
**Space:** O(h)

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
    List<Integer> trav = new ArrayList<>();
    public List<Integer> inorderTraversal(TreeNode root) {
        inorder(root);
        return trav;
    }
    private void inorder(TreeNode root){
        if(root==null) return;
        inorder(root.left);
        trav.add(root.val);
        inorder(root.right);
    }
}
```

---

---
## Quick Revision
Given a binary tree, perform an inorder traversal and return the list of node values in ascending order.

We solve this problem using a recursive approach, traversing the left subtree, visiting the current node, and then traversing the right subtree.

## Intuition
The reason this approach works is that the inorder traversal visits the nodes in the following order: left subtree, current node, right subtree. By recursively traversing the left subtree, we ensure that the node values are visited in ascending order.

## Algorithm
1. Define a recursive function `inorder` that takes a `TreeNode` as input.
2. If the input node is `null`, return immediately.
3. Recursively call `inorder` on the left child of the current node.
4. Add the value of the current node to the result list.
5. Recursively call `inorder` on the right child of the current node.
6. Return the result list from the `inorderTraversal` function.

## Concept to Remember
* Inorder traversal is a type of tree traversal that visits nodes in a specific order (left, current, right).
* Recursive functions can be used to implement tree traversals.
* Java's recursive function call overhead can be optimized using iterative solutions.

## Common Mistakes
* Forgetting to handle the base case (`null` input node).
* Incorrectly traversing the tree (e.g., preorder or postorder instead of inorder).
* Not using a recursive approach and instead implementing an iterative solution.

## Complexity Analysis
- Time: O(n) - where n is the number of nodes in the tree, as we visit each node once.
- Space: O(h) - where h is the height of the tree, due to the recursive call stack.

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
    // Result list to store the inorder traversal
    List<Integer> trav = new ArrayList<>();
    
    public List<Integer> inorderTraversal(TreeNode root) {
        // Call the recursive function to perform inorder traversal
        inorder(root);
        return trav;
    }
    
    private void inorder(TreeNode root){
        // Base case: if the input node is null, return immediately
        if(root==null) return;
        
        // Recursively traverse the left subtree
        inorder(root.left);
        
        // Visit the current node and add its value to the result list
        trav.add(root.val);
        
        // Recursively traverse the right subtree
        inorder(root.right);
    }
}
```

## Interview Tips
* Make sure to understand the problem clearly and ask for clarification if needed.
* Be prepared to explain your thought process and the approach you took to solve the problem.
* Practice implementing recursive solutions and optimize them if possible.
* Consider edge cases (e.g., empty tree, tree with one node) and handle them correctly.

## Revision Checklist
- [ ] Understand the problem and the approach to solve it.
- [ ] Implement the recursive function `inorder` correctly.
- [ ] Test the solution with edge cases and sample inputs.
- [ ] Review and optimize the code for efficiency and readability.

## Similar Problems
* LeetCode: 94. Binary Tree Inorder Traversal
* LeetCode: 145. Binary Tree Postorder Traversal
* LeetCode: 102. Binary Tree Level Order Traversal

## Tags
`Array` `Hash Map` `Tree` `Traversal` `Recursion`
