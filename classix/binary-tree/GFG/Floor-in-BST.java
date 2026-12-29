/*
Definition for Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public int findMaxFork(Node root, int k) {
      return func(root,k,-1);
    }
    private int func(Node root, int k , int currBest){
       if(root==null) return currBest;
       if(root.data <= k) return func(root.right,k,root.data);
       else return func(root.left,k,currBest);
   }
}
