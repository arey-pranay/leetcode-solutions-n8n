# Binary Tree Zigzag Level Order Traversal

**Difficulty:** Medium  
**Language:** Java  
**Tags:** `Array` `Hash Map` `Queue` `Deque` `Binary Tree`  
**Time:** O(N)  
**Space:** O(W)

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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean ltr = true; //not going left to right
        while(!q.isEmpty()){
            int sz = q.size();
            Deque<Integer> temp = new LinkedList<>();
            for(int i =0; i<sz;i++){
                TreeNode curr = q.poll();
                if(ltr) temp.addLast(curr.val); 
                else temp.addFirst(curr.val);
                if(curr.left!=null) q.add(curr.left);
                if(curr.right!=null) q.add(curr.right);
            }
            ltr = !ltr;
            ans.add(new ArrayList<>(temp));
        }   
        return ans;  
    }
}
// [1,2,3,4,null,null,5]
```

---

---
## Quick Revision
Solve a binary tree traversal problem where each level is traversed in a zigzag order, i.e., from left to right in odd levels and from right to left in even levels.
Use a level-order traversal approach with a boolean flag to track the order of traversal at each level.

## Intuition
The problem can be solved by using a level-order traversal approach, where we use a queue to store the nodes at each level. We use a boolean flag to track the order of traversal at each level. When the flag is `true`, we add the nodes to the end of the temporary deque, and when it's `false`, we add them to the front. This ensures that each level is traversed in the correct order.

## Algorithm
1. Check if the root node is null, if so return an empty list.
2. Initialize a queue with the root node and a boolean flag `ltr` to `true`.
3. While the queue is not empty:
	* Get the size of the queue (`sz`).
	* Initialize a temporary deque to store the values at the current level.
	* For each node at the current level:
		+ Dequeue the node and add its value to the temporary deque in the correct order based on the `ltr` flag.
		+ Enqueue the node's children if they exist.
	* Add the temporary deque to the result list and toggle the `ltr` flag.
4. Return the result list.

## Concept to Remember
* Level-order traversal of a binary tree
* Using a queue to store nodes at each level
* Tracking the order of traversal at each level with a boolean flag

## Common Mistakes
* Failing to toggle the `ltr` flag at the end of each level
* Not using a deque to store the values at each level
* Not checking if the root node is null at the beginning of the function

## Complexity Analysis
- Time: O(N) - where N is the number of nodes in the tree, since we visit each node once.
- Space: O(W) - where W is the maximum width of the tree, since we store nodes at each level in the queue and deque.

## Commented Code
```java
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        // Initialize result list and queue
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return ans; // Handle null root

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean ltr = true; // Flag to track order of traversal

        while(!q.isEmpty()){
            int sz = q.size();
            Deque<Integer> temp = new LinkedList<>(); // Initialize temp deque

            // Traverse each node at the current level
            for(int i =0; i<sz;i++){
                TreeNode curr = q.poll();
                // Add value to temp deque in correct order
                if(ltr) temp.addLast(curr.val); 
                else temp.addFirst(curr.val);
                // Enqueue children if they exist
                if(curr.left!=null) q.add(curr.left);
                if(curr.right!=null) q.add(curr.right);
            }
            // Toggle ltr flag and add temp deque to result list
            ltr = !ltr;
            ans.add(new ArrayList<>(temp));
        }   
        return ans;  
    }
}
```

## Interview Tips
* Make sure to toggle the `ltr` flag at the end of each level.
* Use a deque to store the values at each level for efficient addition and removal.
* Handle the case where the root node is null at the beginning of the function.

## Revision Checklist
- [ ] Implement level-order traversal with a queue.
- [ ] Use a boolean flag to track the order of traversal at each level.
- [ ] Handle the case where the root node is null at the beginning of the function.
- [ ] Toggle the `ltr` flag at the end of each level.

## Similar Problems
* Binary Tree Level Order Traversal (LeetCode 102)
* Binary Tree Breadth-First Search (LeetCode 103)
* Binary Tree Vertical Order Traversal (LeetCode 966)

## Tags
`Array` `Hash Map` `Queue` `Deque` `Binary Tree`
