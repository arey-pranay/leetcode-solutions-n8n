class Solution {
    // Root LR
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        while(root!=null){
            if(root.left==null){ans.add(root.val);root = root.right;} // left child hai hi nhi, so no jhnjht (like inorder)
            else {
                TreeNode curr = root.left; // left subtree ka rightmost child dhundhna hai.
                while(curr.right != null && curr.right != root) curr = curr.right;
                if(curr.right == null){// thread lgana pdega. root ko ans me add kra, link bnayi, aur left subtree traverse krne nikl gye
                    ans.add(root.val);
                    curr.right = root; // thread lga diya
                    root = root.left; // ab root ka bacha hua part traverse hoga 2
                } else { // left subtree traverse hogya, purani link tod kr, root ko right pe bhej do
                    curr.right = null;
                    root = root.right;
                }
            }
        }
        // root ke left subtree ke rightmost element se root ka right joda 
        return ans;
    }
}