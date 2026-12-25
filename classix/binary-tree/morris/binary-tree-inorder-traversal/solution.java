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
    public List<Integer> inorderTraversal(TreeNode root) {
        // morris inorder traversal
            // inorder means left then root then right
                // if left is null, then just add root.val, then go right
                // otherwise, create a link from left subtree's rightmost child, to our root
                    // and then go on and traverse left
                    // you'll encounter the newly created link, where node.right = root
                    // at that time you need to realize that you have completed the left subtree, print root and go right
        // beautiful: O(1) space, though O(n^2) time
        ArrayList<Integer> arr = new ArrayList<>();
        TreeNode inPre = null;
        while(root != null){
            if(root.left==null) {arr.add(root.val); root = root.right;}
            else {
                inPre = root.left;
                while(inPre.right != null && inPre.right != root) inPre = inPre.right;
                if(inPre.right == null){ // found the rightmost child for the first time, let's connect it to root
                    inPre.right = root;
                    root = root.left;
                } else { // inPre.right = root then right is already connected to root
                    arr.add(root.val);
                    root = root.right; // cycle (thread) tod do, left subtree done, add value, move right, and restore old structure
                    inPre.right = null;
                }
            }
        }
        
        return arr; 
    }
}
