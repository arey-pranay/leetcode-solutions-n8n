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
    // OLR
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        while(root!=null){
            ans.add(root.val);
            if(root.left==null) root = root.right; // left child hai hi nhi, so no jhnjht (like inorder)
            else {
                TreeNode curr = root.left;
                while(curr.right != null && curr.right != root.right) curr = curr.right;
                curr.right = root.right; // thread lga diya
                root = root.left; // ab root ka bacha hua part traverse hoga 2
            }
        }
        // root ke left subtree ke rightmost element se root ka right joda 
        return ans;
    }
}