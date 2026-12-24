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
    //LRO
    
    
    // USING DESTRUCTIVE TREE FLATTENING
        // pro: ki simpler aur faster hai maybe
        // con: ki tree tut gya 
    public List<Integer> postorderTraversal(TreeNode root) {
   //    postorder = left right root , preorder = root left right
    //    reverse postorder = root right left -- implementing
    //    rev po can be implemented simliar to preorder, just exchange right and left
        List<Integer> ans = new ArrayList<>();
        // isme 2 threads bnege, Left to right and right to root
        while(root!=null){
            ans.add(root.val);
            if(root.right == null) root = root.left;
            else{
                TreeNode curr = root.right; // right subtree ke leftmost child ko root ke left se jodna hai, to come back later
                while(curr.left != null) curr=curr.left; // will stop when leaf, or thread is found
                curr.left = root.left;
                root = root.right;
            }
        }
        Collections.reverse(ans);
        return ans;

    }
}

// destructive tree , same tree dobara nahi banega 