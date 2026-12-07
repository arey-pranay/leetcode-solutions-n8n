# Minimum Cost To Make At Least One Valid Path In A Grid

**Difficulty:** Hard  
**Language:** Java  
**Tags:** `Array` `Breadth-First Search` `Graph Theory` `Heap (Priority Queue)` `Matrix` `Shortest Path` `0-1 BFS` `Dijkstra's Algorithm`  
**Time:** O(m*n)  
**Space:** O(m*n)

---

## Solution (java)

```java
class Solution {
    // static int[] neigh = new int[]{-1,0,1,0,-1};
    // humko neighbour order chahiye-> r,l,b,t
    static int[] xNeigh = new int[]{0,0,1,-1};
    static int[] yNeigh = new int[]{1,-1,0,0};
    
    public int minCost(int[][] grid) {
        // har ek node ka minCost rkhle, ki wahan tk aane ke liye, minimum itna kharcha to krna pdega (dijkstra)
        int m = grid.length, n = grid[0].length;
        Deque<int[]> q = new ArrayDeque<>();
        int[][] minCost = new int[m][n];
        for(int[] temp : minCost) Arrays.fill(temp,Integer.MAX_VALUE);
        minCost[0][0] = 0;
        q.offerFirst(new int[]{0,0});
        while(!q.isEmpty()){
            int[] curr = q.pollFirst();
            int x = curr[0], y = curr[1];
            // if hum signs follow krte jaaye and we reach dest, then return 0;
            // chaaro neighbour me se jo next natural step hai, usko rkhlete hai front me
            // and baaki teeno neighbours me cost add krke unko last me rkhlege
            for(int i=0;i<4;i++){
                int X = x+xNeigh[i], Y = y+yNeigh[i];
                int cost = grid[x][y] == (i+1) ? 0 : 1;
                if(X<0 || Y<0 || X==m || Y==n || minCost[X][Y] <= minCost[x][y]+cost) continue;
                minCost[X][Y] = minCost[x][y] + cost;
                if(cost == 0) q.offerFirst(new int[]{X,Y});
                else q.offerLast(new int[]{X,Y});
            }
        }
        return minCost[m-1][n-1];
    }
}
```

---

---
## Quick Revision
The problem asks to find the minimum cost to make at least one valid path in a grid, where a valid path is a path that follows the given signs and reaches the destination. The solution uses a modified Dijkstra's algorithm to find the minimum cost.

## Intuition
The key insight is to understand that we can reach the destination by following the signs in a natural order (e.g., top to bottom, left to right). We can use a priority queue to keep track of the nodes to visit next, and update the minimum cost for each node based on the cost of reaching it from its neighbors.

## Algorithm

1. Initialize a 2D array `minCost` to store the minimum cost to reach each node, and a priority queue `q` to store the nodes to visit next.
2. Set the minimum cost for the starting node to 0, and add it to the priority queue.
3. While the priority queue is not empty, pop the node with the minimum cost from the queue.
4. For each neighbor of the current node, calculate the cost of reaching it from the current node.
5. If the cost is 0, add the neighbor to the front of the priority queue. Otherwise, add it to the back of the queue.
6. Update the minimum cost for the neighbor based on the cost of reaching it from the current node.
7. Repeat steps 3-6 until the priority queue is empty.
8. Return the minimum cost for the destination node.

## Concept to Remember
* **Dijkstra's algorithm**: a graph search algorithm that finds the shortest path between nodes in a graph.
* **Priority queue**: a data structure that allows efficient insertion and removal of elements based on their priority.
* **Graph traversal**: the process of visiting each node in a graph once.

## Common Mistakes
* **Incorrect implementation of Dijkstra's algorithm**: failing to update the minimum cost for each node, or not using a priority queue correctly.
* **Ignoring the signs**: not following the natural order of signs, or not considering the cost of reaching each node.
* **Inefficient graph traversal**: using an inefficient algorithm to traverse the graph, such as using a recursive approach.

## Complexity Analysis
- Time: O(m*n) - each node is visited once, and the priority queue operations take O(log(m*n)) time.
- Space: O(m*n) - the `minCost` array and priority queue take O(m*n) space.

## Commented Code
```java
class Solution {
    static int[] xNeigh = new int[]{0,0,1,-1};
    static int[] yNeigh = new int[]{1,-1,0,0};

    public int minCost(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Deque<int[]> q = new ArrayDeque<>();
        int[][] minCost = new int[m][n];
        for(int[] temp : minCost) Arrays.fill(temp,Integer.MAX_VALUE);
        minCost[0][0] = 0;
        q.offerFirst(new int[]{0,0});

        while(!q.isEmpty()){
            int[] curr = q.pollFirst();
            int x = curr[0], y = curr[1];

            for(int i=0;i<4;i++){
                int X = x+xNeigh[i], Y = y+yNeigh[i];
                int cost = grid[x][y] == (i+1) ? 0 : 1;
                if(X<0 || Y<0 || X==m || Y==n || minCost[X][Y] <= minCost[x][y]+cost) continue;
                minCost[X][Y] = minCost[x][y] + cost;
                if(cost == 0) q.offerFirst(new int[]{X,Y});
                else q.offerLast(new int[]{X,Y});
            }
        }
        return minCost[m-1][n-1];
    }
}
```
## Interview Tips
* **Pay attention to the signs**: make sure to follow the natural order of signs when traversing the graph.
* **Use a priority queue correctly**: use a priority queue to keep track of the nodes to visit next, and update the minimum cost for each node based on the cost of reaching it from its neighbors.
* **Test your solution**: test your solution with multiple inputs to ensure that it is correct.

## Revision Checklist
- [ ] Implement Dijkstra's algorithm correctly.
- [ ] Use a priority queue correctly.
- [ ] Pay attention to the signs and follow the natural order.
- [ ] Test your solution with multiple inputs.

## Similar Problems
* **Minimum Cost to Reach Destination**: a problem that asks to find the minimum cost to reach a destination in a graph.
* **Shortest Path in a Graph**: a problem that asks to find the shortest path between two nodes in a graph.
* **Graph Traversal**: a problem that asks to traverse a graph and visit each node once.
