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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null) return null;
        else if(root.val>key) root.left = deleteNode(root.left,key); // left child reassign delete krke
        else if(root.val<key) root.right = deleteNode(root.right,key); // right child reassign delete krke
        if(root.val==key){
            if(root.right==null && root.left == null) return null; // leaf node simply deleted
            // 1-child deletion rules
            if(root.right == null) return root.left;
            if(root.left == null) return root.right;
            
            // 2-child deletion would need inorder predecessor or successor
            TreeNode curr = root.right;
            while(curr.left!=null) curr=curr.left;
            root.val = curr.val;
            // reassigning after deleting the found node.
            root.right = deleteNode(root.right,curr.val);
        } 
        return root;
    }
}