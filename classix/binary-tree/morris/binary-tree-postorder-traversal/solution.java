class Solution {
    //LRO
    public List<Integer> postorderTraversal(TreeNode root) {
   //    postorder = left right root , preorder = root left right
    //    and the reverses postorder = root right left -- implementing
    //    rev postorder can be implemented simliar to preorder, just exchange right and left
        List<Integer> ans = new ArrayList<>();
        while(root!=null){
            if(root.right==null){ans.add(root.val);root = root.left;} // left child hai hi nhi, so no jhnjht (like inorder)
            else {
                TreeNode curr = root.right; // right subtree ka leftmost child dhundhna hai.
                while(curr.left != null && curr.left != root) curr = curr.left;
                if(curr.left == null){// thread lgana pdega. root ko ans me add kra, link bnayi, aur left subtree traverse krne nikl gye
                    ans.add(root.val);
                    curr.left = root; // thread lga diya
                    root = root.right; // ab root ka bacha hua part traverse hoga 
                } else { // right subtree traverse hogya, purani link tod kr, root ko left pe bhej do
                    curr.left = null;
                    root = root.left;
                }
            }
        }
        Collections.reverse(ans);
        return ans;

    }
}
