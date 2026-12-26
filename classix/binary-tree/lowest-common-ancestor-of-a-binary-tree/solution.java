/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // 5,2 same side but one of them is ans
        // 6,2 same side but need to find ans
        // 2,0 different side
        if(root == null || root.val == p.val || root.val == q.val) return root;
        TreeNode leftFound = lowestCommonAncestor(root.left,p,q);
        TreeNode rightFound = lowestCommonAncestor(root.right,p,q);
        if(leftFound != null && rightFound != null) return root; // agr koi side null nhi aayi, mtlb curr root hi lca hai, kyuki 1 left me hai node, aur ek right me hai
        return leftFound != null ? leftFound : rightFound; // agr ek side null aayi, mtlb dusra wala jo node hai, wo pehle wale ke niche hai, so LCA is jo bhi milgya
    }
}