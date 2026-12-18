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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean ltr = true; //not going left to right
        while(!q.isEmpty()){
            int sz = q.size();
            Deque<Integer> temp = new LinkedList<>();
            for(int i =0; i<sz;i++){
                TreeNode curr = q.poll();
                if(ltr) temp.addLast(curr.val); 
                else temp.addFirst(curr.val);
                if(curr.left!=null) q.add(curr.left);
                if(curr.right!=null) q.add(curr.right);
            }
            ltr = !ltr;
            ans.add(new ArrayList<>(temp));
        }   
        return ans;  
    }
}
// [1,2,3,4,null,null,5]