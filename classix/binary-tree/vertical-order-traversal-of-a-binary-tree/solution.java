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
    record Node(int level, TreeNode node){}
    record Pair(int hl, int val){}
    
    TreeMap<Integer,List<Pair>> tm = new TreeMap<>();
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Queue<Node> q = new LinkedList<>();
        q.add(new Node(0,root));
        int hl = 0;
        while(!q.isEmpty()){
            int sz = q.size();
            for(int i=0;i<sz;i++){
                Node curr = q.poll();
                int currLevel = curr.level;
                TreeNode currNode = curr.node;
                List<Pair> old = tm.getOrDefault(currLevel, new ArrayList<>());
                int m = old.size();
                int toAdd = m; // jis index tk same horizontal and vertical levels hai, and bde number mil rhe hai
                while(toAdd>0){
                    Pair lastPair = old.get(toAdd-1);                    
                    if(lastPair.hl==hl && lastPair.val > currNode.val) toAdd--;
                    else break;
                }
                old.add(toAdd,new Pair(hl,currNode.val));                    
                tm.put(currLevel,old);
                if(currNode.left != null) q.add(new Node(currLevel-1,currNode.left));
                if(currNode.right != null) q.add(new Node(currLevel+1,currNode.right));
            }   
            hl++;
        }
        List<List<Integer>> ans = new ArrayList<>();
        for(List<Pair> l : tm.values()) {
            List<Integer> temp = new ArrayList<>();
            for(Pair p : l) temp.add(p.val());
            ans.add(temp);
        }
        return ans;
    }
}