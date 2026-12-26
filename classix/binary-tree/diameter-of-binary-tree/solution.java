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
    int max = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        diameterFor(root);
        return max;
    }
    public int diameterFor(TreeNode root){
        if(root==null) return 0;
        // a node's diameter is its left diameter + right diameter
        int ld = diameterFor(root.left);
        int rd = diameterFor(root.right);
        max = Math.max(max,ld+rd); // current node pe diameter ki value is leftdiameter + right diameter
        return Math.max(ld,rd)+1; // parent ko hum max value hi denge, kyuki dono me se longer path lena hai isme
    }
}