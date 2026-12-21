# Vertical Order Traversal Of A Binary Tree

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Hash Map` `Tree` `Breadth-First Search`  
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
    record Node(int level, TreeNode node){}
    record Pair(int hl, int val){}
    
    TreeMap<Integer,List<Pair>> tm = new TreeMap<>();
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Queue<Node> q = new LinkedList<>();
        q.add(new Node(0,root));
        int hl = 0;
        while(!q.isEmpty()){
            int sz = q.size();
            for(int i=0;i<sz;i++){
                Node curr = q.poll();
                int currLevel = curr.level;
                TreeNode currNode = curr.node;
                List<Pair> old = tm.getOrDefault(currLevel, new ArrayList<>());
                int m = old.size();
                int toAdd = m; // jis index tk same horizontal and vertical levels hai, and bde number mil rhe hai
                while(toAdd>0){
                    Pair lastPair = old.get(toAdd-1);                    
                    if(lastPair.hl==hl && lastPair.val > currNode.val) toAdd--;
                    else break;
                }
                old.add(toAdd,new Pair(hl,currNode.val));                    
                tm.put(currLevel,old);
                if(currNode.left != null) q.add(new Node(currLevel-1,currNode.left));
                if(currNode.right != null) q.add(new Node(currLevel+1,currNode.right));
            }   
            hl++;
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(List<Pair> l : tm.values()) {
            List<Integer> temp = new ArrayList<>();
            for(Pair p : l) temp.add(p.val());
            ans.add(temp);
        }
        return ans;
    }
}
```

---

---
## Quick Revision
Vertical Order Traversal Of A Binary Tree is a problem where we need to traverse a binary tree in a vertical order, i.e., from left to right and top to bottom. We solve this problem by using a level order traversal (BFS) approach with a HashMap to store the nodes at each level.

## Intuition
The key insight here is to realize that we can use a queue to store the nodes at each level, and a HashMap to store the nodes at each level in the order of their horizontal distance from the root. We can then iterate through the levels and build the result list.

## Algorithm
1. Use a queue to store the nodes at each level, along with their horizontal distance from the root.
2. Use a HashMap to store the nodes at each level in the order of their horizontal distance from the root.
3. Iterate through the levels, and for each level, iterate through the nodes in the order of their horizontal distance from the root.
4. Add the nodes at each level to the result list.
5. Finally, return the result list.

## Concept to Remember
* Level order traversal (BFS) is a common approach for traversing trees.
* Using a HashMap to store intermediate results can be an efficient way to solve problems.
* Understanding the concept of horizontal distance from the root is crucial for this problem.

## Common Mistakes
* Failing to understand the concept of horizontal distance from the root.
* Not using a HashMap to store the nodes at each level in the order of their horizontal distance from the root.
* Not iterating through the levels in the correct order.

## Complexity Analysis
- Time: O(N) - We visit each node once.
- Space: O(N) - We store each node in the queue and HashMap.

## Commented Code
```java
// Definition for a binary tree node.
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    // Record to store the node and its level
    record Node(int level, TreeNode node) {}
    
    // Record to store the horizontal distance and value
    record Pair(int hl, int val) {}
    
    // TreeMap to store the nodes at each level
    TreeMap<Integer, List<Pair>> tm = new TreeMap<>();
    
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        // Queue to store the nodes at each level
        Queue<Node> q = new LinkedList<>();
        q.add(new Node(0, root));
        int hl = 0;
        
        while (!q.isEmpty()) {
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                Node curr = q.poll();
                int currLevel = curr.level;
                TreeNode currNode = curr.node;
                
                // Get the list of pairs for the current level
                List<Pair> old = tm.getOrDefault(currLevel, new ArrayList<>());
                
                // Find the correct position to add the current node
                int m = old.size();
                int toAdd = m;
                while (toAdd > 0) {
                    Pair lastPair = old.get(toAdd - 1);
                    if (lastPair.hl == hl && lastPair.val > currNode.val) toAdd--;
                    else break;
                }
                
                // Add the current node to the list
                old.add(toAdd, new Pair(hl, currNode.val));
                
                // Update the TreeMap
                tm.put(currLevel, old);
                
                // Add the children of the current node to the queue
                if (currNode.left != null) q.add(new Node(currLevel - 1, currNode.left));
                if (currNode.right != null) q.add(new Node(currLevel + 1, currNode.right));
            }
            
            // Increment the horizontal distance
            hl++;
        }
        
        // Build the result list
        List<List<Integer>> ans = new ArrayList<>();
        for (List<Pair> l : tm.values()) {
            List<Integer> temp = new ArrayList<>();
            for (Pair p : l) temp.add(p.val());
            ans.add(temp);
        }
        
        return ans;
    }
}
```

## Interview Tips
* Make sure to understand the concept of horizontal distance from the root.
* Use a HashMap to store the nodes at each level in the order of their horizontal distance from the root.
* Iterate through the levels in the correct order.
* Use a queue to store the nodes at each level.
* Make sure to update the TreeMap correctly.

## Revision Checklist
- [ ] Understand the concept of horizontal distance from the root.
- [ ] Use a HashMap to store the nodes at each level.
- [ ] Iterate through the levels in the correct order.
- [ ] Use a queue to store the nodes at each level.
- [ ] Update the TreeMap correctly.

## Similar Problems
* LeetCode 103: Binary Tree Zigzag Level Order Traversal
* LeetCode 107: Binary Tree Level Order Traversal II
* LeetCode 199: Binary Tree Right Side View

## Tags
`Array` `Hash Map` `Tree` `Breadth-First Search`
