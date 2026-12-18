# Binary Tree Preorder Traversal

**Difficulty:** Easy  
**Language:** Java  
**Tags:** `Array` `Hash Map` `Binary Tree` `Tree Traversal` `Preorder` `Inorder` `Postorder`  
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
    List<Integer> ans = new ArrayList<>();
    public List<Integer> preorderTraversal(TreeNode root) {
        pre(root);
        return ans;
    }
    public void pre(TreeNode root){
        if(root==null) return;
        ans.add(root.val);
        pre(root.left);
        pre(root.right);
    }
}
```

---

---

## Quick Revision
Preorder traversal of a binary tree visits the root node first, then recursively traverses the left and right subtrees. We can solve this problem by using a recursive approach to traverse the tree in pre-order.

## Intuition
The key insight here is to recognize that we need to visit the root node before its children. This is because in pre-order traversal, we want to explore the tree from the top down. By visiting the root node first, we ensure that we process its value before processing the values of its children.

## Algorithm
1. Create a recursive helper function `pre` that takes a `TreeNode` as input.
2. In the `pre` function, first check if the input `TreeNode` is null. If it is, return immediately.
3. Add the value of the current `TreeNode` to the `ans` list.
4. Recursively call the `pre` function on the left child of the current `TreeNode`.
5. Recursively call the `pre` function on the right child of the current `TreeNode`.
6. In the `preorderTraversal` function, call the `pre` function on the input `TreeNode` and return the `ans` list.

## Concept to Remember
*   Recursive functions: How to write and use recursive functions to solve problems.
*   Tree traversal: Understanding the different types of tree traversals (pre-order, in-order, post-order) and how to implement them.
*   Base cases: Knowing how to handle base cases in recursive functions to avoid stack overflows.

## Common Mistakes
*   Forgetting to handle the base case (null `TreeNode`) in the recursive function.
*   Not initializing the `ans` list before using it to store the result.
*   Confusing the order of operations in the recursive function (e.g., visiting the left child before the right child).

## Complexity Analysis
- Time: O(n) - where n is the number of nodes in the tree, because we visit each node exactly once.
- Space: O(h) - where h is the height of the tree, because that's the maximum depth of the recursive call stack.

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
    List<Integer> ans = new ArrayList<>(); // Initialize the answer list

    public List<Integer> preorderTraversal(TreeNode root) {
        // Call the recursive helper function on the input TreeNode
        pre(root);
        return ans; // Return the answer list
    }

    public void pre(TreeNode root) {
        // Base case: If the TreeNode is null, return immediately
        if (root == null) return;
        // Add the value of the current TreeNode to the answer list
        ans.add(root.val);
        // Recursively call the pre function on the left child
        pre(root.left);
        // Recursively call the pre function on the right child
        pre(root.right);
    }
}
```

## Interview Tips
*   Make sure to understand the problem statement clearly before starting to code.
*   Use a recursive approach to solve this problem, as it is the most intuitive and efficient way.
*   Don't forget to handle the base case (null `TreeNode`) in the recursive function.
*   Use a clear and concise naming convention for your functions and variables.

## Revision Checklist
- [ ] Understand the problem statement and the requirements for the solution.
- [ ] Use a recursive approach to solve the problem.
- [ ] Handle the base case (null `TreeNode`) in the recursive function.
- [ ] Use a clear and concise naming convention for functions and variables.

## Similar Problems
*   LeetCode 94. Binary Tree Inorder Traversal
*   LeetCode 145. Binary Tree Postorder Traversal

## Tags
`Array` `Hash Map` `Binary Tree` `Tree Traversal` `Preorder` `Inorder` `Postorder`
