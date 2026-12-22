class Solution {
    public ArrayList<Integer> leftView(Node root) {
        //left view mtlb har ek horizontal level ka first node. (har row  ka)
        ArrayList<Integer> ans = new ArrayList<>();
        if(root==null) return ans;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
          int sz = q.size();
          int old = ans.size();
          for(int i=0;i<sz;i++){
            Node currNode = q.poll();
            if(old == ans.size()) ans.add(currNode.data);
            if(currNode.left != null) q.add(currNode.left);
            if(currNode.right != null) q.add(currNode.right);
          }
        }
        return ans;
    }
}
