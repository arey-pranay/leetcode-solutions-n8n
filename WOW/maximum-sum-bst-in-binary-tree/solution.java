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
    // entire right subtree kbhi root se chhota number nhi aayega na.
    class Answer{
        boolean isBST; 
        int sum;
        int min;
        int max;
        Answer(boolean isBST, int sum, int max, int min){
            this.isBST = isBST; this.sum = sum; this.max = max; this.min = min;
        }
    }
    int maxSum = Integer.MIN_VALUE;
    public int maxSumBST(TreeNode root) {
        func(root);
        return Math.max(0,maxSum);
    }
    public Answer func(TreeNode root){
        if(root==null) return new Answer(true,0,Integer.MIN_VALUE,Integer.MAX_VALUE);
        Answer ans = new Answer(false, root.val,Integer.MIN_VALUE,Integer.MAX_VALUE);
        int leftVal = root.left == null ? root.val-1 : root.left.val;
        int rightVal = root.right == null ? root.val+1: root.right.val;
        Answer leftAns = func(root.left);
        Answer rightAns = func(root.right);
        ans.min = Math.min(leftAns.min,root.val);
        ans.max = Math.max(rightAns.max,root.val);
        ans.sum += leftAns.sum + rightAns.sum;
        if(leftAns.max < root.val && rightAns.min > root.val && leftAns.isBST && rightAns.isBST) ans.isBST = true;
        if(ans.isBST) maxSum = Math.max(maxSum, ans.sum);
        return ans;
    }
   
}