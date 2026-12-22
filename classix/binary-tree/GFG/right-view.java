
class Solution {
    public ArrayList<Integer> rightView(Node root) {
        //right view mtlb har ek horizontal level ka last node. (har row  ka)
        ArrayList<Integer> ans = new ArrayList<>();
        if(root==null) return ans;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
          int sz = q.size();
          int old = ans.size();
          for(int i=0;i<sz;i++){
            Node currNode = q.poll();
            if(i == sz-1) ans.add(currNode.data);
            if(currNode.left != null) q.add(currNode.left);
            if(currNode.right != null) q.add(currNode.right);
          }
        }
        return ans;
    }
}
