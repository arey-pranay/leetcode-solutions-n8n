# Binary Tree Level Order Traversal

**Difficulty:** Medium  
**Language:** Java  
**Tags:** `Array` `Hash Map` `Queue` `Tree Traversal` `Level Order Traversal`  
**Time:** O(N)  
**Space:** O(N)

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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int sz = q.size();
            List<Integer> temp = new ArrayList<>();
            for(int i=0;i<sz;i++){
                TreeNode curr = q.poll();
                temp.add(curr.val);
                if(curr.left!=null)q.offer(curr.left);
                if(curr.right!=null)q.offer(curr.right);
            }
            ans.add(temp);
        }
        return ans;
    }
}
```

---

---

## Quick Revision
Given a binary tree, this problem requires writing an algorithm to traverse the tree level by level and return the values of each level in a list.

## Intuition
The problem can be solved by using a queue to keep track of the nodes at each level. We start by adding the root node to the queue, then we enter a loop where we dequeue all nodes at the current level, add their values to the result list, and enqueue their children.

## Algorithm
1. Check if the root node is null, if so return an empty list.
2. Create a queue and add the root node to it.
3. While the queue is not empty, do the following:
	* Get the size of the current level (i.e., the number of nodes in the queue).
	* Create a temporary list to store the values of the current level.
	* For each node at the current level, dequeue it, add its value to the temporary list, and enqueue its children if they exist.
	* After processing all nodes at the current level, add the temporary list to the result list.
4. Return the result list.

## Concept to Remember
*   **Queue Data Structure**: A queue is a First-In-First-Out (FIFO) data structure, where elements are added to the end and removed from the front.
*   **Level Order Traversal**: A traversal method that visits all nodes at each level before moving on to the next level.
*   **Tree Traversal**: A method to visit every node in a tree data structure.

## Common Mistakes
*   **Not Handling Null Nodes Correctly**: Failing to return an empty list when the input tree is null.
*   **Incorrect Queue Operations**: Using `offer` and `poll` in the wrong order or missing to process nodes at each level.
*   **Not Initializing the Result List Correctly**: Not initializing the result list to store the values of each level.
*   **Not Adding Child Nodes to the Queue**: Not adding child nodes to the queue, resulting in missing nodes at each level.

## Complexity Analysis
- Time: O(N) - where N is the number of nodes in the tree, since we visit each node once.
- Space: O(N) - due to the queue storing up to N nodes at the highest level.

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
    public List<List<Integer>> levelOrder(TreeNode root) {
        // Initialize the result list
        List<List<Integer>> ans = new ArrayList<>();

        // Check if the tree is null, return an empty list if so
        if(root == null) return ans;

        // Initialize the queue with the root node
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        // Process nodes at each level
        while(!q.isEmpty()){
            // Get the size of the current level
            int sz = q.size();

            // Create a temporary list to store values of the current level
            List<Integer> temp = new ArrayList<>();

            // Process all nodes at the current level
            for(int i = 0; i < sz; i++){
                // Dequeue a node, add its value to the temporary list, and enqueue its children
                TreeNode curr = q.poll();
                temp.add(curr.val);
                if(curr.left != null) q.offer(curr.left);
                if(curr.right != null) q.offer(curr.right);
            }

            // Add the temporary list to the result list
            ans.add(temp);
        }

        // Return the result list
        return ans;
    }
}
```

## Interview Tips
*   Be careful with the edge case where the input tree is null.
*   Use a queue to keep track of nodes at each level, it simplifies the code and improves readability.
*   Focus on the level order traversal algorithm, it's a key concept in tree traversal.

## Revision Checklist
- [ ] Understand the problem and the requirements
- [ ] Implement the level order traversal algorithm using a queue
- [ ] Handle the null input case correctly
- [ ] Use a temporary list to store values at each level
- [ ] Review the code for clarity and readability

## Similar Problems
*   LeetCode 102. Binary Tree Level Order Traversal II
*   LeetCode 103. Binary Tree Zigzag Level Order Traversal
*   LeetCode 589. N-ary Tree Preorder Traversal

## Tags
`Array` `Hash Map` `Queue` `Tree Traversal` `Level Order Traversal`
